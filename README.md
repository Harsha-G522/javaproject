# Java Library Manager

A simple console-based Java application for managing a small library inventory.

## Features

- Add books
- View all books
- Search books by title
- Lend and return books
- Exit the application

## Requirements

- Java 17 or later
- Maven 3.8 or later

## Run the project

If you have Maven installed, you can run the project using the following commands:

```powershell
mvn compile
mvn exec:java -Dexec.mainClass="com.example.library.LibraryApp"
```

If you don't have Maven installed, you can run the project using the Java command directly:

```powershell
javac -d out src\main\java\com\example\library\*.java
java -cp out com.example.library.LibraryApp
```

## Project structure

```text
src/
└── main/
    └── java/
        └── com/example/library/
            ├── LibraryApp.java
            └── Book.java
```
