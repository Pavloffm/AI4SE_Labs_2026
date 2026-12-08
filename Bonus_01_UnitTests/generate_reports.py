#!/usr/bin/env python
"""
Python script to obtain JaCoCo and PIT reports for the unit tests in the
Apache Commons CSV repository.

This script performs the following steps:
1. Sets up SSL trust store for Maven (if needed).
2. Cleans the Maven build directory.
3. Runs unit tests with JaCoCo coverage agent and generates a coverage report.
4. Runs PIT mutation testing and generates a mutation coverage report.

Usage:
    python generate_reports.py

Prerequisites:
    - Java JDK (8 or 17+ recommended; 8 may have SSL certificate issues)
    - Apache Maven 3.6+
    - Python 3.x
    - Internet access (for downloading Maven dependencies)
"""

import os
import ssl
import sys
import shutil
import socket
import subprocess
import urllib.request
from pathlib import Path


PROJECT_DIR = Path(__file__).parent.resolve() / "commons-csv"

# PIT mutation testing plugin version (configured in pom.xml)
PIT_VERSION = "1.15.8"

# Report directories (relative to project root)
JACOCO_REPORT_DIR = PROJECT_DIR / "target" / "site" / "jacoco"
PIT_REPORT_DIR = PROJECT_DIR / "target" / "pit-reports"

# Maven Central host for SSL certificate download
MAVEN_CENTRAL_HOST = "repo.maven.apache.org"

# Common Java installation paths to check
JAVA_PATHS = [
    "C:\\Program Files\\Java\\jdk-21.0.11",
    "C:\\Program Files\\Java\\jdk-17",
    "C:\\Program Files\\Java\\jdk-11",
    "C:\\Program Files\\Java\\jdk1.8.0_202",
    "C:\\Program Files (x86)\\Java\\jdk1.8.0_202",
    "/usr/lib/jvm/java-21-openjdk",
    "/usr/lib/jvm/java-17-openjdk",
    "/usr/lib/jvm/java-11-openjdk",
    "/usr/lib/jvm/java-8-openjdk",
    "/usr/local/java/jdk",
]


def find_java_home():
    """Find the Java home directory by checking common locations."""
    java_home = os.environ.get("JAVA_HOME")
    if java_home and Path(java_home).exists():
        return java_home

    for path in JAVA_PATHS:
        if Path(path).exists():
            return path

    java_path = shutil.which("java")
    if java_path:
        return str(Path(java_path).parent.parent)

    return None


def download_maven_central_cert():
    """Download the SSL certificate from Maven Central using Python's SSL module.

    Python's ssl module on Windows uses the system certificate store (Schannel),
    which is separate from Java's trust store. This allows us to download
    certificates that Java cannot verify on its own.
    """
    context = ssl.create_default_context()

    sock = socket.create_connection((MAVEN_CENTRAL_HOST, 443))
    ssl_sock = context.wrap_socket(sock, server_hostname=MAVEN_CENTRAL_HOST)

    cert_der = ssl_sock.getpeercert(binary_form=True)

    ssl_sock.close()
    sock.close()

    if not cert_der:
        raise RuntimeError("No certificate received from server")

    return cert_der


def setup_ssl_trust_store():
    """Set up SSL trust store for Maven to access Maven Central.

    This handles environments where Java's trust store does not contain
    the necessary certificates to connect to Maven Central over HTTPS.
    It downloads the certificate using Python's SSL module (which trusts
    the system certificate store on Windows) and creates a custom trust
    store that Maven can use.
    """
    java_home = find_java_home()
    if not java_home:
        print("[WARNING] Could not find Java home. SSL trust store not configured.")
        return False

    os.environ["JAVA_HOME"] = java_home

    keytool = Path(java_home) / "bin" / "keytool"
    if not keytool.exists():
        keytool = Path(java_home) / "bin" / "keytool.exe"
    if not keytool.exists():
        print(f"[WARNING] keytool not found in {java_home}. SSL trust store not configured.")
        return False

    trust_store = Path(os.environ.get("USERPROFILE", os.environ.get("HOME", ""))) / ".m2" / "truststore.jks"

    # Check if trust store already exists
    if trust_store.exists():
        os.environ["MAVEN_OPTS"] = (
            f"-Djavax.net.ssl.trustStore={trust_store} "
            f"-Djavax.net.ssl.trustStorePassword=changeit "
            + os.environ.get("MAVEN_OPTS", "")
        ).strip()
        os.environ["JAVA_TOOL_OPTIONS"] = (
            f"-Djavax.net.ssl.trustStore={trust_store} "
            f"-Djavax.net.ssl.trustStorePassword=changeit "
            + os.environ.get("JAVA_TOOL_OPTIONS", "")
        ).strip()
        print(f"[OK] Using existing SSL trust store: {trust_store}")
        return True

    # Download the certificate using Python's SSL module
    cert_file = Path(os.environ.get("TEMP", os.environ.get("TMP", "/tmp"))) / "maven-central-cert.der"
    try:
        print("[INFO] Downloading Maven Central SSL certificate...")
        cert_der = download_maven_central_cert()
        cert_file.write_bytes(cert_der)
    except Exception as e:
        print(f"[WARNING] Could not download certificate: {e}")
        print("[WARNING] SSL trust store not configured. Maven may fail if it cannot connect to Maven Central.")
        return False

    # Create trust store using keytool
    trust_store.parent.mkdir(parents=True, exist_ok=True)
    result = subprocess.run(
        [
            str(keytool),
            "-importcert",
            "-alias", "maven-central",
            "-file", str(cert_file),
            "-keystore", str(trust_store),
            "-storepass", "changeit",
            "-noprompt",
        ],
        capture_output=True,
        text=True,
    )

    if result.returncode != 0:
        print(f"[WARNING] keytool failed: {result.stderr}")
        return False

    # Set environment variables for Maven
    os.environ["MAVEN_OPTS"] = (
        f"-Djavax.net.ssl.trustStore={trust_store} "
        f"-Djavax.net.ssl.trustStorePassword=changeit"
    )
    os.environ["JAVA_TOOL_OPTIONS"] = (
        f"-Djavax.net.ssl.trustStore={trust_store} "
        f"-Djavax.net.ssl.trustStorePassword=changeit"
    )

    print(f"[OK] SSL trust store configured at {trust_store}")
    return True


# Module-level variables to store full paths to executables
_JAVA_PATH = None
_MVN_PATH = None


def check_prerequisites():
    """Verify that required tools are installed and available in PATH."""
    global _JAVA_PATH, _MVN_PATH
    _JAVA_PATH = shutil.which("java")
    _MVN_PATH = shutil.which("mvn")

    missing = []
    if not _JAVA_PATH:
        missing.append("java")
    if not _MVN_PATH:
        missing.append("mvn")
    if missing:
        print(f"[ERROR] Missing required tools: {', '.join(missing)}")
        print("Please install them and ensure they are in your PATH.")
        sys.exit(1)

    java_home = find_java_home()
    if java_home:
        os.environ["JAVA_HOME"] = java_home

    java_ver = subprocess.run(
        [_JAVA_PATH, "-version"], capture_output=True, text=True
    ).stderr.strip().splitlines()[0]
    mvn_ver = subprocess.run(
        [_MVN_PATH, "--version"], capture_output=True, text=True
    ).stdout.strip().splitlines()[0]

    print(f"[OK] Java: {java_ver}")
    print(f"[OK] Maven: {mvn_ver}")


def run_maven(goals, description):
    """
    Execute a Maven command with the specified goals/phases.

    Args:
        goals: List of Maven goals or lifecycle phases to execute.
        description: Human-readable description of this step.

    Returns:
        True if the command succeeded, False otherwise.
    """
    separator = "=" * 70
    print(f"\n{separator}")
    print(f"[INFO] {description}")
    print(f"[INFO] Command: mvn {' '.join(goals)}")
    print(separator)

    result = subprocess.run(
        [_MVN_PATH, "-e", "-B"] + goals,
        cwd=str(PROJECT_DIR),
    )

    if result.returncode != 0:
        print(f"\n[ERROR] Maven command failed (exit code {result.returncode}).")
        return False

    print(f"\n[OK] {description} completed successfully.")
    return True


def find_jacoco_report():
    """Locate the JaCoCo HTML index page if it exists."""
    report_file = JACOCO_REPORT_DIR / "index.html"
    return report_file if report_file.exists() else None


def find_pit_reports():
    """Locate PIT HTML reports, sorted newest first."""
    reports = []
    if PIT_REPORT_DIR.exists():
        for subdir in sorted(
            PIT_REPORT_DIR.iterdir(),
            key=lambda p: p.name,
            reverse=True,
        ):
            report_file = subdir / "index.html"
            if report_file.exists():
                reports.append(report_file)
    return reports


def print_summary(jacoco_ok, pit_ok):
    """Print a summary of where the reports were generated."""
    separator = "=" * 70
    print(f"\n{separator}")
    print("[INFO] Report Summary")
    print(separator)

    # JaCoCo report
    if jacoco_ok:
        report = find_jacoco_report()
        if report:
            print(f"\n[JaCoCo] Coverage report:")
            print(f"  Path: {report}")
            print(f"  URL:  file://{report}")
        else:
            print("\n[JaCoCo] Report file not found.")
            print(f"  Expected: {JACOCO_REPORT_DIR / 'index.html'}")
    else:
        print("\n[JaCoCo] Report generation failed.")

    # PIT reports
    if pit_ok:
        reports = find_pit_reports()
        if reports:
            print(f"\n[PIT] Mutation testing report(s):")
            for report in reports:
                print(f"  Path: {report}")
                print(f"  URL:  file://{report}")
        else:
            print("\n[PIT] Report file not found.")
            print(f"  Expected: {PIT_REPORT_DIR}")
    else:
        print("\n[PIT] Report generation failed.")

    print(f"\n{separator}")


def main():
    """Main entry point for the report generator."""
    print("Apache Commons CSV - Report Generator (JaCoCo + PIT)")
    print(f"Working directory: {PROJECT_DIR}")

    check_prerequisites()

    # Set up SSL trust store for Maven (handles environments with corporate proxies)
    setup_ssl_trust_store()

    # Step 1: Clean previous build artifacts
    run_maven(
        ["clean"],
        "Step 1/3: Cleaning build artifacts",
    )

    # Step 2: Generate JaCoCo coverage report
    # - commons.jacoco.haltOnFailure=false: do not fail the build if
    #   coverage thresholds are not met (still generate the report)
    # - maven.test.failure.ignore=true: continue even if some tests fail
    #   so the coverage report can still be generated
    # - jacoco:report: generates the HTML report from the exec file
    jacoco_ok = run_maven(
        [
            "test",
            "jacoco:report",
            "-Dcommons.jacoco.haltOnFailure=false",
            "-Dmaven.test.failure.ignore=true",
            "-Dcheckstyle.skip=true",
            "-Dspotbugs.skip=true",
            "-Dpmd.skip=true",
        ],
        "Step 2/3: Running unit tests with JaCoCo coverage",
    )

    # Step 3: Generate PIT mutation testing report
    # - jacoco.skip=true: disable the JaCoCo agent to avoid interference
    #   with PIT's own coverage tracking during mutation testing
    # - maven.test.failure.ignore=true: continue even if some tests fail
    # - Mutation testing can take several minutes depending on the project size
    pit_ok = run_maven(
        [
            "test",
            "-Djacoco.skip=true",
            "-Dmaven.test.failure.ignore=true",
            "-Dcheckstyle.skip=true",
            "-Dspotbugs.skip=true",
            "-Dpmd.skip=true",
            f"org.pitest:pitest-maven:{PIT_VERSION}:mutationCoverage",
        ],
        "Step 3/3: Running PIT mutation testing (this may take several minutes)",
    )

    print_summary(jacoco_ok, pit_ok)

    if not (jacoco_ok and pit_ok):
        sys.exit(1)

    print("\n[DONE] All reports generated successfully.")


if __name__ == "__main__":
    main()
