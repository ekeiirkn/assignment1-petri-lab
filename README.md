# Petri Lab

## 1. Overview

Petri Lab simulates a colony of microbes over eight ticks. Each microbe spends energy based on its size, then divides if it has at least 80 units left. A microbe dies when its energy reaches zero. The program prints a report after each tick and identifies the strongest survivor at the end.

[UML class diagram](docs/classes.png)

## 2. Compile and run

Use JDK 17 or newer. Run these commands from the directory containing this README.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Sample output

### Simulation (Ticks 1–3)
![Main output 1](docs/screenshots/main1.png)

### Simulation (Ticks 4–6)
![Main output 2](docs/screenshots/main2.png)

### Simulation (Ticks 7–8 and final results)
![Main output 3](docs/screenshots/main3.png)

### Test results
![Test results](docs/screenshots/tests.png)

## 4. Design and debugging

### Why are there no setters for species, energy or generation?

A microbe keeps its species for life. Eating, metabolism and division control its energy. A daughter belongs to the generation immediately after its parent. Public setters would let callers bypass those rules.

### Why does tick() save the original count?

Each call to add() increases count. Saving the starting count in before keeps newborns out of the current turn. Even though a newborn has at most 50 energy, this approach also avoids checking it for division and keeps the turn order independent of the energy threshold.

### Debugging notes

The issue was that newborn microbes could be
processed during the same tick in which they were created.
Saving the original number of microbes in the before
variable prevents this issue. Newborn microbes are now
processed only from the next tick.

## 5. AI use

GPt prepared the diagram and documentation. It also explained the program and clarified how the code works. And also structured the code and text to make it more understandable for a reader.
