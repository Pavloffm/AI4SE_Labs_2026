# Feature model and contracts
`Feature.java`, `RelicVault.java`, `ToggleContext.java`, and `ToggleDoctrine.java` define the feature state, persistence API, evaluation inputs, and strategy contract.
MUST consider all store and strategy implementations before changing these public types. Preserve feature identity, group, permissions, and custom-property round trips.
