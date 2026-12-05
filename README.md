# Java Programs

A collection of Java practice programs, coursework assignments, and notes. Each
`.java` file is a small, independent example; there is no shared application
entry point or external dependency.

## Contents

- `JAVA/` — introductory programs and basic calculations
- `Assignment01/` — classes and objects, methods, and prime numbers
- `Assignment02/` — variables and input, a number series, and decimal-to-paise conversion
- `Assignment03/` — electricity-bill and compound-interest examples
- `array/` — one- and two-dimensional arrays and related examples
- `string/` — string comparison, immutability, and `StringBuffer` examples
- `Nep_Que_And_Ans/` — question-and-answer files

## Requirements

Install a Java Development Kit (JDK) so `javac` and `java` are available on
your `PATH`.

## Compile and run

From the project root, compile an individual source file into a separate output
directory, then run its class:

```sh
mkdir -p out
javac -d out Assignment01/PrimeRange.java
java -cp out PrimeRange
```

For a source file in the `string` package, use its fully qualified class name:

```sh
javac -d out string/constructor.java
java -cp out string.constructor
```

Replace the source path and class name with the program you want to run. In
VS Code, the included `.vscode/launch.json` provides Java launch configurations;
the Java extensions must be installed.