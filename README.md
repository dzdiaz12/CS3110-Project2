# Class Definition and Object Instantiation Syntax Checker

CS3110 Group Project 2 that uses a Context-Free Grammar (CFG) to validate the syntax of a simplified object-oriented programming language.

## Features
- Validate class declarations.
- Validate method definitions, return types, and parameters.
- Validate object instantiation using the `new` keyword.
- Validate method calls and arguments.
- Validate assignment statements and arithmetic expressions.
- Detect and report invalid syntax.

## Implementation
The project is implemented in Java and consists of two main components:

- **Lexer:** Converts source code into individual tokens.
- **Parser:** Validates the sequence of tokens against the context-free grammar.

## Project Structure
- `Main.java` - Main program and user input.
- `TokenType.java` - Enumeration of token types.
- `Token.java` - Represents an individual token.
- `Lexer.java` - Tokenizes the input program.
- `Parser.java` - Validates syntax using the CFG.
- `TestCases.java` - Tests valid and invalid input programs.

## To Run
TBD