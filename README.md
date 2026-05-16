# Tony Compiler

> This project is being developed for the course "Compilers" (2026) at the Harokopio University of Athens.

## Built With

* **Java 8** - The core programming language.
* **[Apache Maven](https://maven.apache.org/)** - Dependency management and build automation.
* **[JFlex](https://jflex.de/)** - Lexer generator.
* **[CUP](http://www2.cs.tum.edu/projects/cup/)** - Parser generator.

## Project Structure

* `src/main/jflex/lexer.jflex`: The JFlex specification file containing the regular expressions for Tony's tokens.
* `src/main/cup/parser.cup`: The CUP specification file.
* `src/main/java/gr/hua/dit/compiler/Main.java`: The entry point of the compiler.
* `pom.xml`: The maven configuration file.

## Prerequisites

* Java Development Kit (JDK) 8 or higher
* Apache Maven

## Build Instructions

To compile and generate the JAR file run:

```bash
mvn clean package
```

## Execution
To run the full compiler pipeline:
```shell
java -jar target/compiler-0.0.2.jar <path_to_tony_file>
```

### Optional Flags
Lexical Analysis: 
```shell
java -jar target/compiler-0.0.2.jar -printTokens <path_to_tony_file>
```
Syntax Analysis: 
```shell
java -jar target/compiler-0.0.2.jar -printAST <path_to_tony_file>
```
Semantic Analysis: 
```shell
java -jar target/compiler-0.0.2.jar -printSymbols <path_to_tony_file>
```

---
### Created By:
| Ονοματεπώνυμο         | Email                    |
|-----------------------|--------------------------|
| Πολίτης Αλέξιος       | it2023100@hua.gr         |
