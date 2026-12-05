# AWK Interpreter — Java

A custom interpreter for a subset of the AWK programming language, built in Java for ICSI 311. The project explores how programming languages are processed, from lexical analysis and recursive-descent parsing to abstract syntax trees and runtime evaluation.

Rather than relying on an existing AWK implementation or parser generator, the project implements its own language-processing components using Java's standard library.

## Features

- Lexical analysis of keywords, identifiers, numeric literals, strings, patterns, and operators.
- Token tracking with source line and character positions.
- Recursive-descent parsing of expressions, statements, and function definitions.
- Object-oriented abstract syntax tree (AST) representing language constructs.
- Runtime expression evaluation and control-flow handling.
- AWK-style scalar values, associative array representations, and global/local variable maps.
- File-processing and field-separation infrastructure.
- Built-in function implementations using Java lambda expressions.
- JUnit tests for parser, token manager, and interpreter components.

## Architecture

```mermaid
flowchart TD
    A[AWK source file] --> B[Lexer]
    B --> C[Token stream]
    C --> D[Recursive-descent parser]
    D --> E[Abstract syntax tree]
    E --> F[Interpreter]
    G[Input records] --> F
    F --> H[Runtime values and output]
```

The diagram represents the intended complete execution pipeline. The current command-line entry point performs lexical analysis and constructs parser and interpreter objects, but does not yet invoke full parsing and execution.

### 1. Lexical analysis

`Lexer` converts source text into a linked list of typed tokens. `StringHandler` manages character-level navigation, while hash maps associate language keywords and symbols with token types. Each token stores information about its type, value, and source position.

### 2. Syntax analysis

`Parser` implements recursive-descent parsing. It uses `TokenManager` to look ahead, match expected tokens, and consume the token stream. Separate parsing methods represent different grammar rules and operator precedence levels.

### 3. Abstract syntax tree

The AST models language elements as Java classes. `ProgramNode` organizes function definitions and action blocks, while specialized nodes represent expressions, assignments, loops, conditions, and function calls.

### 4. Runtime evaluation

`Interpreter` contains methods for evaluating expression nodes, processing statements, handling return and loop-control signals, and invoking functions. Runtime values are represented by `InterpreterDataType` and `InterpreterArrayDataType`. The internal `LineManager` contains record and field-processing logic.

## Language Constructs

The following constructs have lexer, parser, AST, or interpreter implementations in the repository. End-to-end AWK compatibility is not yet verified.

| Category | Constructs |
| --- | --- |
| Program structure | `BEGIN`, `END`, functions, action blocks |
| Expressions | Arithmetic, comparison, Boolean logic, concatenation, ternary expressions |
| Assignments | Assignment and compound-assignment operators |
| Control flow | `if`, `else`, `while`, `do while`, `for`, `for ... in` |
| Statement control | `break`, `continue`, `return`, `delete` |
| Data access | Variables, array references, field references (`$n`) |
| Pattern operations | Regular expression matching and negated matching |
| Built-in routines | `print`, `printf`, `length`, `index`, `tolower`, `toupper`, `substr`, `split`, `match`, `sub`, `gsub`, `getline`, `next` |

Built-in routines are represented using Java functions and `BuiltinFunctionDefinitionNode`. Their registration, argument handling, and AWK-specific semantics still require integration work.

## Technologies

| Technology | Purpose |
| --- | --- |
| Java | Language implementation and runtime |
| Java Collections | Token streams, AST collections, symbol tables, and arrays |
| Java Optional | Representing optional grammar elements and evaluation results |
| Java Regex | Pattern matching and string operations |
| Java NIO | Reading source and input files |
| Java functional interfaces | Built-in function implementations |
| JUnit 4 | Component-level unit tests |
| IntelliJ IDEA | Included Java module configuration |

## Getting Started

### Requirements

- JDK 11 or newer
- IntelliJ IDEA or a terminal with `javac` and `java`
- JUnit 4.13.1 and Hamcrest 1.3 if running the included tests

### Compile the interpreter

Clone or extract the source repository and open a terminal in its root directory. The main Java classes do not require third-party runtime dependencies.

On macOS or Linux (including WSL):

```bash
mkdir -p out
find . -maxdepth 1 -name '*.java' ! -name '*Test*.java' -exec javac -d out {} +
```

Alternatively, open the project in IntelliJ IDEA, configure a JDK, and use the included module configuration.

### Run the current command-line entry point

Create a file named `example.awk` containing a simple AWK snippet, such as:

```awk
BEGIN { print "Hello, AWK!" }
```

Run:

```bash
java -cp out Main example.awk
```

The current `Main` class reads the source file and prints its tokens. The example is for inspecting lexical analysis; it is not a claim that the current CLI executes the AWK script and prints its result.

## Testing

The repository contains four JUnit test classes:

| Test class | Coverage areas |
| --- | --- |
| `TokenManagerTests.java` | Token lookahead, matching, and consumption |
| `ParserTest.java` | Functions, actions, expressions, and AST construction |
| `ParserTest2.java` | Statement parsing, loops, and function calls |
| `InterpreterTests.java` | Arithmetic, comparisons, logical operations, patterns, and runtime helpers |

To run the tests in IntelliJ IDEA, configure the JUnit 4 dependency and run the test classes. This archive was reviewed statically; compilation and test execution were not verified because a JDK was unavailable in the review environment.

## Project Structure

All Java source files are located in the repository root. The main components are grouped below by responsibility.

| Component | Key files |
| --- | --- |
| Entry point | `Main.java` |
| Lexer | `Lexer.java`, `StringHandler.java`, `Token.java`, `TokenType.java` |
| Parser | `Parser.java`, `TokenManager.java` |
| AST foundations | `Node.java`, `StatementNode.java`, `ProgramNode.java`, `BlockNode.java` |
| Expression nodes | `OperationNode.java`, `AssignmentNode.java`, `ConstantNode.java`, `VariableReferenceNode.java`, `TernaryNode.java`, `PatternNode.java` |
| Control-flow nodes | `IfNode.java`, `ForNode.java`, `ForEachNode.java`, `WhileNode.java`, `DoWhileNode.java`, `BreakNode.java`, `ContinueNode.java`, `ReturnNode.java` |
| Functions | `FunctionDefinitionNode.java`, `FunctionCallNode.java`, `BuiltinFunctionDefinitionNode.java` |
| Runtime | `Interpreter.java`, `InterpreterDataType.java`, `InterpreterArrayDataType.java`, `ReturnType.java`, `ReturnTypes.java` |
| Tests | `TokenManagerTests.java`, `ParserTest.java`, `ParserTest2.java`, `InterpreterTests.java` |

## Current Status and Roadmap

This is an educational language interpreter prototype, not a drop-in replacement for standard AWK implementations. Several components have substantial implementations, but the complete execution pipeline remains unfinished.

Potential improvements:

- Connect `Main` to `Parser.Parse()` and `Interpreter.InterpretProgram()`.
- Complete parsing and execution of multi-action programs and ordinary record-processing blocks.
- Complete built-in function registration and invocation.
- Correct record iteration, field indexing, and AWK-specific type conversion behavior.
- Strengthen parser error messages and source-position diagnostics.
- Add end-to-end tests using sample AWK scripts and expected outputs.
- Introduce Maven or Gradle for reproducible builds and test automation.

## Engineering Highlights

- Designing a language-processing pipeline from source text to AST evaluation.
- Implementing recursive-descent parsing and expression precedence without a parser generator.
- Applying inheritance, polymorphism, and composition to model a programming language.
- Using data structures and functional interfaces to support token processing, variable environments, and runtime operations.

## Author

**Onari Romain** — ICSI 311 coursework

[GitHub](https://github.com/OnariRomain1)
