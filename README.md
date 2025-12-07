# Task Tracker
A simple task tracking application written in Java. It allows users to create, update, delete, and list tasks with different statuses. Tasks are stored in a JSON file for persistence.

## Features
- Create tasks with descriptions.
- Update task descriptions and statuses (Todo, In Progress, Done).
- Delete tasks.
- List tasks by status.
- Persist tasks in a JSON file.

## Requirements
- Java Development Kit (JDK) 8 or higher.
- A text editor or IDE for Java development.

## Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/iitp-rakesh/TaskTracker.git
   ```
2. Navigate to the project directory:
   ```bash
   cd TaskTracker/src
   ```
3. Compile the Java files:
   ```bash
   javac *.java   
   ```
4. Run the application:
   ```bash
   java TaskTracker <command> [arguments]
   ```
## Usage
The application supports the following commands:
- `add <description>`: Adds a new task with the given description.
- `update <task_id> <new_description>`: Updates the description of the task with the specified ID.
- `mark-done <task_id>`: Updates the status of the task with the specified ID to "Done".
- `mark-in-progress <task_id>`: Updates the status of the task with the specified ID to "In Progress".
- `delete <task_id>`: Deletes the task with the specified ID.
- `list [status]`: Lists all tasks, optionally filtered by status (Todo, In Progress, Done).
