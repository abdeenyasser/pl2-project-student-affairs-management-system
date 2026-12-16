# Student Affairs Management System (Java OOP + Swing)

## Run
Needs JDK 8+. Run from the project root (the folder that contains `src` and `data`):

    ./run.sh

or by hand:

    javac -d out src/model/*.java src/io/*.java src/manager/*.java src/gui/*.java src/main/*.java
    java -cp out main.Main

In IntelliJ / Eclipse: the working directory must be the project root, main class `main.Main`.

## Accounts
| Role       | Username | Password | Notes                        |
|------------|----------|----------|------------------------------|
| Admin      | admin    | Uni@2026 | change it in `data/users.csv` |
| Instructor | ahmed    | 1234     | teaches CS101, CS201         |
| Instructor | mona     | 1234     | teaches IS101                |
| Student    | omar / sara / youssef | 1234 |                       |

## Packages
- `model`   : User (abstract) -> Admin / Instructor / Student, Department, Program, Course, Registration, Grade, Attendance, AcademicHistory
- `manager` : the logic, one manager per entity
- `io`      : FileManager - saves / loads everything in `data/*.csv` (fields separated by `|`)
- `gui`     : Swing screens (a tab is shown only if the user has its permission)
- `main`    : Main + AppData (holds the managers)
