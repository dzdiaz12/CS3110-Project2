# Class Definition and Object Instantiation Syntax Checker

## 1. Project Overview

CS3110 Group Project 2 implements a syntax checker for a simplified object-oriented programming language using a Context-Free Grammar (CFG).

The program uses a lexer and recursive-descent parser to validate:

- Class declarations
- Method definitions
- Return types and parameters
- Object instantiation
- Method calls and arguments
- Assignment statements
- Return statements
- Arithmetic and nested expressions
- String and numeric literals

The program reports whether the input is syntactically valid and provides descriptive error messages with line numbers for invalid inputs.

## 2. Prerequisites

- Java Development Kit (JDK) 17 or newer recommended
- Git
- Command-line terminal

No external libraries are required.

## 3. Build

Run the following commands from the repository root:

```bash
mkdir -p out
javac -d out src/*.java tests/*.java
```

## 4. Run on One Input

To enter source code interactively:

```bash
java -cp out Main
```

Enter the source code and type `END` on a separate line when finished.

Example valid input:

```java
class MyClass {
    int add(int a, int b) {
        return a + b;
    }
}

MyClass obj = new MyClass();
obj.add(5, 10);
```

Alternatively, validate source code stored in a text file:

```bash
java -cp out Main input.txt
```

## 5. Reproduce Test Results

Run the automated test suite:

```bash
java -cp out ParserTest
```

The test suite contains 25 valid and invalid input cases covering grammar rules, nested expressions, boundary cases, and error handling.

To save the test results:

```bash
mkdir -p results
java -cp out ParserTest > results/test-results.txt
```

## Repository Structure

- `src/` — Java source code
- `model/grammar.bnf` — Formal context-free grammar
- `tests/` — Automated test cases and test programs
- `results/` — Recorded test results
- `LICENSE` — MIT License

## Limitations

The syntax checker implements a simplified object-oriented language rather than the complete Java language. Semantic validation, including variable declarations, type compatibility, and method existence, is outside the project's scope.

The original grammar was extended to support return statements, string literals, nested expressions, optional method bodies, and multiple method calls. Arithmetic productions were rewritten to resolve operator precedence ambiguity.

## Use of Generative AI

OpenAI ChatGPT was used to assist with the development of the lexer, token classes, recursive-descent parser, main program, grammar revisions, test cases, and documentation. The implementation was reviewed, compiled, and tested by Dylan Diaz.