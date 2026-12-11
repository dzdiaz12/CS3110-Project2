Class Definition and Object Instantiation Syntax Checker

1. Project Overview

CS3110 Group Project 2 uses a Context-Free Grammar (CFG) to validate the syntax of a simplified object-oriented programming language.

The syntax checker is designed to validate:

Class declarations

Method definitions

Return types and parameters

Object instantiation

Method calls and arguments

Assignment statements and arithmetic expressions

2. Prerequisites

Java Development Kit (JDK) 17 or newer (recommended)

Git

Terminal or command-line interface

No external Java libraries are required for the lexer.

3. Build

Run the following commands from the repository root:

mkdir -p out
javac -d out src/*.java tests/LexerTest.java

4. Run on One Input

The lexer can currently be tested using:

java -cp out LexerTest

Full syntax checker execution instructions will be added once the parser and main program are completed.

5. Reproduce Report Tables

The complete test suite will contain at least 25 test cases covering valid syntax, invalid syntax, boundary cases, nested expressions, and error handling.

Instructions for running the complete test suite will be added after integration.

Repository Structure

src/ — Java source code

model/ — Formal context-free grammar

tests/ — Test cases and test runner

results/ — Recorded test results

docs/ — Project report and diagrams

LICENSE — MIT License