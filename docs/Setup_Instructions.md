# Setup Instructions

## JDK Version Used
```
PS C:\Users\TGF\OneDrive\Desktop\LearnTrack\LearnTrack> java -version
java version "25.0.5.0.3" 2026-10-25 LTS
Java(TM) SE Runtime Environment (build 25.0.5.0.3+1-LTS-2)
Java HotSpot(TM) 64-Bit Server VM (build 25.0.5.0.3+1-LTS-2, mixed mode, sharing)
```

## Tools
- JDK: Oracle JDK 25 (LTS)
- Editor: Visual Studio Code with the Java extension pack
- OS: Windows

## Hello World Run

### Running from VS Code
I created `Main.java` in the `com.airtribe.learntrack.ui` package and clicked
the **Run** button above the `main` method. The terminal printed:

```
Hello, World!
```

### Running from the terminal
From the project root:

```
javac -d bin src/com/airtribe/learntrack/ui/Main.java
java -cp bin com.airtribe.learntrack.ui.Main
```

- `javac` compiles the `.java` source file into a `.class` bytecode file inside `bin`.
- `java` starts the JVM, which loads that `.class` file and runs it.

### Screenshot
![Hello World output](screenshot.png)