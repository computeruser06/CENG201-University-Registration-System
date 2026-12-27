# University Course Registration System

Data structures project written in Java. It does not use the built-in `LinkedList`, `Stack` or `Queue` classes.

## Tasks

| Task | Topic | Main classes |
|---|---|---|
| Task 1 | Singly linked list of students | `Student`, `StudentList` |
| Task 2 | Queue (FIFO) of registration requests | `RegistrationRequest`, `RegistrationQueue` |
| Task 3 | Stack (LIFO) of dropped courses | `DropRecord`, `DropStack` |
| Task 4 | All three together, with bubble sort by GPA | `UniversitySystem` |

Each task has its own `Main.java`.

## How to run

In IntelliJ IDEA, open the project and run the `Main` class of a task.

From the terminal, in the project folder:

```
javac -d out src/Task1/*.java src/Task2/*.java src/Task3/*.java src/Task4/*.java
java -cp out Task1.Main
```

Change `Task1.Main` to `Task2.Main`, `Task3.Main` or `Task4.Main` for the other tasks.

## Time complexity

| Operation | Worst case |
|---|---|
| `addStudent`, `removeStudent`, `findStudent` | O(n) |
| `enqueue`, `dequeue` | O(1) |
| `push`, `pop`, `peek` | O(1) |
| `bubbleSort` | O(n²) |
