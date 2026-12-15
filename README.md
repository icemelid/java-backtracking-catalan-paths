# Java Backtracking Catalan Paths

Java implementation of Catalan paths using recursion and backtracking.

This project explores algorithmic problem-solving through constrained grid path generation, recursive exploration and backtracking.

## Overview

Given an `n × n` grid, generate all valid paths from the top-left corner to the bottom-right corner.

The allowed movements are:

- `R`: Move one step to the right.
- `D`: Move one step down.

A valid path must satisfy the following constraints:

- Exactly `n` right movements and `n` down movements.
- At every point in the path, the number of down movements cannot exceed the number of right movements.
- The path must reach the destination.

## Mathematical Background

The number of valid paths corresponds to the Catalan numbers.

The nth Catalan number is:

\[
C_n = \frac{1}{n+1}\binom{2n}{n}
\]

For example:

| Grid size (n) | Valid paths |
|---|---:|
| 1 | 1 |
| 2 | 2 |
| 3 | 5 |
| 4 | 14 |
| 5 | 42 |
| 6 | 132 |

## Technologies

- Java 17
- Apache Maven
- JUnit 5 (planned)

## Project Structure

```text
src/
├── main/
│   └── java/
│       └── com/icemelid/catalanpaths/
│           ├── Main.java
│           └── generator/
│               └── CatalanPathGenerator.java
└── test/
    └── java/
```

## Getting Started

### Requirements

- JDK 17 or later
- Apache Maven 3.9+

### Build

```bash
mvn clean package
```

### Run

```bash
java -cp target/classes com.icemelid.catalanpaths.Main
```

## Development Roadmap

- [x] Define the Catalan path problem.
- [ ] Implement recursive path generation.
- [ ] Introduce backtracking.
- [ ] Add path validation.
- [ ] Implement Catalan number calculation.
- [ ] Add JUnit 5 unit tests.
- [ ] Analyze algorithmic complexity.

## Learning Objectives

- Understand recursive problem-solving.
- Implement backtracking algorithms in Java.
- Explore combinatorial constraints.
- Connect algorithmic solutions with Catalan numbers.
- Practice clean code and unit testing.

---

**Author:** [icemelid](https://github.com/icemelid)
