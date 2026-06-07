# Setup Instructions

## 1. Install JDK

1. Download a JDK from Oracle, Eclipse Temurin, or another trusted vendor.
2. Install JDK 8 or later. This project was verified with `javac 18.0.2.1`.
3. Add the JDK `bin` directory to the `PATH` environment variable.

Screenshot suggestion for submission: capture the JDK installer or installed JDK folder.

## 2. Verify Java

Run:

```powershell
java -version
javac -version
```

Expected result:

```text
java version "18..."
javac 18...
```

Screenshot suggestion for submission: capture terminal output showing both commands.

## 3. Compile MediTrack

From the project root:

```powershell
$files = Get-ChildItem -Recurse src\main\java\com\airtribe,src\test\java\com\airtribe -Filter *.java | ForEach-Object FullName
javac -d out $files
```

Screenshot suggestion for submission: capture successful compilation with no errors.

## 4. Run MediTrack

```powershell
java -cp out com.airtribe.meditrack.Main
```

To load CSV sample data:

```powershell
java -cp out com.airtribe.meditrack.Main --loadData
```

Screenshot suggestion for submission: capture the console menu.

## 5. Run Manual Tests

```powershell
java -cp out com.airtribe.meditrack.test.TestRunner
```

Screenshot suggestion for submission: capture all test pass messages.

## 6. GitHub Submission

```powershell
git init
git add .
git commit -m "Complete MediTrack Java assignment"
git branch -M main
git remote add origin <your-repository-url>
git push -u origin main
```

Email subject:

```text
Java Assignment - [Your Name]
```
