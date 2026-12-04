# Time-based evaluation
`ReleaseDateFlipStrategy.java` gates by date; `OfficeHourStrategy.java` uses `HourInterval.java` ranges.
Keep configured date/hour formats stable. Test boundary instants and interval endpoints rather than relying on wall-clock-only assertions.
