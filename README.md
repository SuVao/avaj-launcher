# Avaj Launcher

A Java project repository organised around an aircraft and weather-simulation domain.

## Repository contents

The source tree is separated into domain-oriented packages:

- `aircrafts/`: aircraft-related classes.
- `coordinates/`: coordinate model.
- `exceptions/`: exception types.
- `simulation/`: simulation-related classes.
- `tower/`: tower and observer-related classes.
- `weather/`: weather-related classes.

The repository also contains a PlantUML class diagram (`global.puml`), its rendered image (`avaj_uml.png`), and a sample scenario file (`scenario.txt`).

## Current implementation status

The current `src/Main.java` entry point accepts one file path and prints its lines. It does not yet start the aircraft simulation. The UML diagram describes a proposed design with aircraft types, a weather tower, and factory/provider classes; treat the diagram as design documentation rather than proof that every class or pattern is implemented.

## Compile the current Java sources

With a JDK installed:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

Run the current entry point with a text file:

```bash
java -cp out Main scenario.txt
```

This currently displays the contents of the supplied file.

## Design artefacts

- `global.puml`: editable PlantUML class diagram source.
- `avaj_uml.png`: rendered diagram.
- `scenario.txt`: sample scenario data.

## Next steps

To complete the simulation, connect scenario parsing to the domain model, implement the simulation lifecycle, and verify aircraft registration, weather updates, and output behaviour against the project specification.
