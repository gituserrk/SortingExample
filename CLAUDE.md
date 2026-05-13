# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

A Java 17 Maven project (`org.modmed:SortingExample`) focused on sorting algorithm examples.

## Build & Run Commands

```powershell
# Compile
mvn compile

# Run tests
mvn test

# Run a single test class
mvn test -Dtest=YourTestClassName

# Run a single test method
mvn test -Dtest=YourTestClassName#methodName

# Package
mvn package

# Clean and rebuild
mvn clean install
```

## Project Structure

Standard Maven layout (to be populated):

```
src/
  main/java/org/modmed/   # Production source code
  test/java/org/modmed/   # Test classes
```

## Key Configuration

- **Java version**: 17 (source and target)
- **Group ID**: `org.modmed`
- **Artifact ID**: `SortingExample`
- No external dependencies declared yet — add them to `pom.xml` under `<dependencies>`.