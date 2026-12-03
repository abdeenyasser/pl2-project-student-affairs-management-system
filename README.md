# Student Affairs Management System — Java OOP Skeleton

Console-only starter based on the provided UML. Requires JDK 8+.

Compile from project root:
```bash
javac -d out src/model/*.java src/io/*.java src/manager/*.java src/main/*.java
java -cp out main.Main
```

All managers share `io.FileManager`. Data paths are relative to the project root, e.g. `data/students.csv`. Records use `|` as the delimiter. Related object references (student, course, department, program) must be reconnected after loading by the integration code. `ProgramManager` is included for team separation; the UML also places program operations under `DepartmentManager`. Permission checks must be called by the relevant operations before final submission. The pass mark of 50 in `GradeManager` is a placeholder to confirm with your instructor.
