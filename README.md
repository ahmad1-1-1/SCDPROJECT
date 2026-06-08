TodoListApp is a simple Java desktop application for managing a to-do list. The project demonstrates practical implementation of Event Handling, Exception Handling, Code Refactoring, Unit Testing, and Git & GitHub.

Users can add tasks, mark tasks as complete, remove tasks, and save/load tasks from a local file (tasks.txt). The GUI is built using Swing, providing a clean and interactive interface.

Key Features
Graphical User Interface (GUI) with BorderLayout and GridLayout.
Add, remove, and mark tasks as complete.
Save tasks to a file and load tasks from a file.
Input validation and error handling.
Simple persistent storage via text file.
Mandatory Concepts Implemented
1. Event Handling
Buttons (Add, Remove, Complete, Save, Load) trigger actions using ActionListener lambda expressions.
User actions update the task list dynamically in the GUI.
2. Exception Handling
Handles empty input when adding a task.
Handles file I/O errors when saving/loading tasks.
Error messages are displayed using JOptionPane.
3. Code Refactoring
Modular design with separate methods:
addTask() – validates input and adds a task
removeTask() – removes the selected task
completeTask() – marks a task as complete
saveTasks() – saves tasks to a file
loadTasks() – loads tasks from a file
Clean naming conventions and removal of redundant code.
4. Unit Testing
Core logic (addTask, removeTask, completeTask, saveTasks, loadTasks) can be tested independently.
File operations are modular, enabling testing for correct persistence behavior.
5. Git & GitHub
The project can be maintained using Git:
Push to a GitHub repository with meaningful commit messages.
Track development history.
README documentation included.
Minimum Functional Requirements Implemented
Input validation (empty task not allowed)
Proper error messages using dialog boxes
Graphical user interface (GUI) using Swing
Persistent storage via file system

<img width="940" height="488" alt="image" src="https://github.com/user-attachments/assets/978747cd-de5a-4800-9d68-071c71816f3c" />
