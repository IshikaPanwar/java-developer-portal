# Java Developer Portal

A beginner-friendly Java repository with Hello World, build tool setup (Maven and Gradle), and foundational Data Structures & Algorithms (DSA) examples.

**Repository:** [java-developer-portal](https://github.com/IshikaPanwar/java-developer-portal)

## Java Version

This project targets **Java 17** (LTS). Set `JAVA_HOME` to a JDK 17 installation before building or running.

Verify your version:

```bash
java -version
```

You should see version `17` or higher.

## Build Tools

| Tool   | Version   | Role                          |
|--------|-----------|-------------------------------|
| Maven  | **3.9.5** | Primary build tool (`pom.xml`) |
| Gradle | **8.0**   | Alternative setup (`build.gradle`) |

## Project Structure

```
src/main/java/com/example/
├── HelloWorld.java        # First program
├── ArrayExample.java      # Arrays and traversal
├── BinarySearch.java      # Search in sorted array
├── BubbleSort.java        # Sorting algorithm
├── LinkedListExample.java # Linked list basics
├── StackExample.java      # LIFO stack
└── QueueExample.java      # FIFO queue
```

## Branches

| Branch         | Focus                                      |
|----------------|--------------------------------------------|
| `main`         | Complete project (default)                 |
| `hello-world`  | Getting started with HelloWorld            |
| `dsa-basics`   | Data structures and algorithms examples    |
| `maven-setup`  | Maven build configuration                  |
| `gradle-setup` | Gradle build configuration                 |

## How to Run with Maven

**Prerequisites:** JDK 17 and [Maven 3.9.5](https://maven.apache.org/download.cgi) or newer.

```bash
# Compile
mvn clean compile

# Run HelloWorld (default main class)
mvn exec:java

# Run a specific example
mvn exec:java -Dexec.mainClass="com.example.BinarySearch"
mvn exec:java -Dexec.mainClass="com.example.ArrayExample"
mvn exec:java -Dexec.mainClass="com.example.BubbleSort"
mvn exec:java -Dexec.mainClass="com.example.LinkedListExample"
mvn exec:java -Dexec.mainClass="com.example.StackExample"
mvn exec:java -Dexec.mainClass="com.example.QueueExample"
```

## How to Run with Gradle

**Prerequisites:** JDK 17. Use the included Gradle Wrapper (Gradle 8.0).

```bash
# Windows
gradlew.bat clean build
gradlew.bat run

# Run a specific example
gradlew.bat runExample -PmainClass=com.example.BinarySearch
```

On macOS/Linux, use `./gradlew` instead of `gradlew.bat`.

## DSA Examples Overview

| Class                | What it demonstrates |
|----------------------|------------------------|
| `HelloWorld`         | Entry point; prints the welcome message for the portal. |
| `ArrayExample`       | Creating an array, looping with index and enhanced for-loop, finding the maximum value. |
| `BinarySearch`       | Efficient search on a **sorted** array by repeatedly halving the search range. |
| `BubbleSort`         | Simple comparison-based sort; adjacent swaps until the array is ordered. |
| `LinkedListExample`  | Custom singly linked list with nodes, `addLast`, and traversal. |
| `StackExample`       | LIFO stack using `Deque`: push, peek, and pop. |
| `QueueExample`       | FIFO queue using `Queue`: offer, peek, and poll. |

## Quick Start

1. Clone the repository:
   ```bash
   git clone https://github.com/IshikaPanwar/java-developer-portal.git
   cd java-developer-portal
   ```
2. Ensure Java 17 is installed.
3. Run with Maven: `mvn clean compile exec:java`
4. Or run with Gradle: `gradlew.bat run` (Windows)

## License

This project is provided for learning and use in the developer portal.
