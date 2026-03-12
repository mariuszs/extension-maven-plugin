# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

A Maven plugin (`com.skillpanel:extension-maven-plugin`) that provides a `touch` goal — creates a timestamp file. Targets Java 8, Maven 3.3.9+.

## Build Commands

```bash
mvn clean compile          # Compile
mvn test                   # Unit tests (JUnit 4 + maven-plugin-testing-harness)
mvn verify -Prun-its       # Integration tests (maven-invoker-plugin, BeanShell verification)
mvn install                # Build and install locally
```

Run a single test:
```bash
mvn test -Dtest=MyMojoTest
mvn test -Dtest=MyMojoTest#testSomething
```

## Architecture

Single-mojo plugin following standard Maven plugin conventions:

- **`MyMojo`** (`src/main/java/com/skillpanel/MyMojo.java`) — `@Mojo(name = "touch")`, bound to `PROCESS_SOURCES` phase. Takes `outputDirectory` parameter (defaults to `${project.build.directory}`), creates `touch.txt` in it.
- **Unit tests** use `MojoRule` from maven-plugin-testing-harness with a test project POM at `src/test/resources/project-to-test/pom.xml`.
- **Integration tests** live in `src/it/` — the invoker plugin runs them against `simple-it/`, with `verify.groovy` asserting the output file exists. IT POMs use `@property@` template variable filtering.
