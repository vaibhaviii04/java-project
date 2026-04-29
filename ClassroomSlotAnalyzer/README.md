## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).

## Run the application

1. Open terminal at project root:
   - `c:\Users\Sonmathi lakshya R J\Desktop\Projects\ClassroomSlotAnalyzer\ClassroomSlotAnalyzer`
2. Compile source code:
   - `javac -d bin src\*.java src\module\*.java src\model\*.java src\ui\*.java`
3. Run CLI demo:
   - `java -cp bin Main`

Output should show `CSV Loaded Successfully`, followed by schedule and booking status.

## Run UI mode

1. In `src/Main.java`, set `main` to instantiate UI:

```java
import ui.MainUI;

public class Main {
    public static void main(String[] args) {
        new MainUI();
    }
}
```

2. Compile again and run:
   - `javac -d bin src\*.java src\module\*.java src\model\*.java src\ui\*.java`
   - `java -cp bin Main`

3. In the UI window:
   - Use `Upload CSV` and select a timetable file (e.g., `src/data/titimetable.csv`)
   - Select classroom, click `Show Schedule` or `Show Free Slots`
   - Enter day/date/slot and press `Book` for bookings.
