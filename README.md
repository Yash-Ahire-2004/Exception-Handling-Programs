# Exception Handling in Java

This repository contains comprehensive examples and demonstrations of Java exception handling concepts. It covers checked exceptions, unchecked exceptions, custom exceptions, exception propagation, and stack trace handling.

## Directory Structure

### 📁 Checked Exception/
Programs demonstrating **checked exceptions** that must be declared and handled:
- `DeclaringCheckedException.java` - How to declare checked exceptions
- `UnderstandingCheckedException.java` - Understanding checked exception behavior
- `UnderstandingFileNotFoundException.java` - File not found exception examples

### 📁 Custom Exception/
Programs showing how to create and use **custom exceptions**:
- `BankAccount.java` - Bank account operations with custom exceptions
- `CustomExceptionWithCheckedException.java` - Custom checked exceptions
- `CustomExceptionWithUnCheckedException.java` - Custom unchecked exceptions
- `InsufficientBankBalance.java` - Custom exception for insufficient funds
- `InvalidAgeException.java` - Custom exception for invalid age
- `VotingSystem.java` - Voting system with custom validation

### 📁 Exception Propogation/
Programs demonstrating **exception propagation** and handling:
- `ExceptionPropogationWithHandlingMechanism.java` - Handling exceptions at different levels
- `ExceptionPropogationWithoutHandlingMechanism.java` - Exception propagation without handling

### 📁 Print Stack Trace/
Programs showing **stack trace printing** and debugging:
- `PrintStackTraceMethod.java` - Different methods to print stack traces

### 📁 UnChecked Exception/
Programs demonstrating **unchecked exceptions** (RuntimeException):
- `TryCatchBlock.java` - Basic try-catch block usage
- `TryCatchBlockButCatchIsNotSuitable.java` - Inappropriate catch handling
- `UnderstandingArithmeticException.java` - Arithmetic exception examples
- `UnderstandingTryWithMultipleCatch.java` - Multiple catch blocks
- `UnderstandingTryWithMultipleCatchProgram2.java` - Additional multi-catch examples
- `FinallyWhenExceptionHasGeneratedAndHandled.java` - Finally block with handled exceptions
- `FinallyWhenExceptionHasGeneratedButNotHandled.java` - Finally with unhandled exceptions
- `FinallyWhenExceptionHasNotGenerated.java` - Finally block when no exception occurs
- `UsingParentTypeOfRefernceVariableInCatchBlock.java` - Using parent exception types in catch blocks

## Key Concepts Covered

### Checked vs Unchecked Exceptions
- **Checked Exceptions**: Must be declared with `throws` or handled with try-catch
- **Unchecked Exceptions**: Inherit from `RuntimeException`, don't require declaration

### Exception Handling
- Try-catch blocks for exception handling
- Multiple catch blocks for different exception types
- Finally blocks that execute regardless of exception occurrence
- Try-with-resources for automatic resource management

### Custom Exceptions
- Creating application-specific exceptions
- Extending `Exception` for checked exceptions
- Extending `RuntimeException` for unchecked exceptions

### Exception Propagation
- How exceptions propagate up the call stack
- Handling exceptions at different levels
- Method signatures with throws clause

## How to Run

Each Java file can be compiled and run individually:

```bash
javac FileName.java
java FileName
```

## Learning Path

1. Start with **UnChecked Exception/** to understand basic exception handling
2. Move to **Checked Exception/** to learn about compile-time checked exceptions
3. Explore **Custom Exception/** to create your own exceptions
4. Study **Exception Propogation/** to understand how exceptions flow through code
5. Review **Print Stack Trace/** for debugging techniques
