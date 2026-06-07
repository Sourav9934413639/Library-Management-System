# MediTrack

MediTrack is a console-based Java healthcare appointment and billing system for the Airtribe Java assignment.

It demonstrates:

- Java package structure and JVM-friendly command-line execution
- Encapsulation, inheritance, polymorphism, abstraction, interfaces
- Deep cloning, immutability, enums, static initialization
- Collections, generics, comparators, iterators, equals/hashCode
- Custom exceptions, exception chaining, try-with-resources
- CSV persistence and Java serialization
- Threads, synchronization, `AtomicInteger`, `TimerTask`
- Singleton, Factory, Strategy, Template Method, and Observer patterns
- Java 8+ streams and lambdas
- Manual testing through `TestRunner`

## Project Structure

```text
docs/
  JavaDocs.md
  JVM_Report.md
  Setup_Instructions.md
data/
  patients.csv
  doctors.csv
  appointments.csv
src/
  main/java/com/airtribe/meditrack/
    Main.java
    constants/
    entity/
    exception/
    interfaces/
    service/
    util/
  test/java/com/airtribe/meditrack/test/
    TestRunner.java
```

## Compile

From the project root:

```powershell
javac -d out $(Get-ChildItem -Recurse src\main\java\com\airtribe,src\test\java\com\airtribe -Filter *.java | ForEach-Object FullName)
```

If PowerShell command substitution is awkward in your terminal, use:

```powershell
$files = Get-ChildItem -Recurse src\main\java\com\airtribe,src\test\java\com\airtribe -Filter *.java | ForEach-Object FullName
javac -d out $files
```

## Run Console App

```powershell
java -cp out com.airtribe.meditrack.Main
```

Load sample CSV data on startup:

```powershell
java -cp out com.airtribe.meditrack.Main --loadData
```

## Run Manual Tests

```powershell
java -cp out com.airtribe.meditrack.test.TestRunner
```

## Generate JavaDocs

```powershell
$files = Get-ChildItem -Recurse src\main\java\com\airtribe -Filter *.java | ForEach-Object FullName
javadoc -d docs\javadoc $files
```

## Notes

- CSV data is stored under `data/`.
- Serialized snapshots are stored under `data/meditrack.ser`.
- The base package is `com.airtribe.meditrack`.
- Java package name `interfaces` is used instead of `interface` because `interface` is a reserved Java keyword.

## Author

Sourav Kumar Sinha