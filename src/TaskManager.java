import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskManager {
    private final Path TASKS_JSON = Path.of("tasks.json");
    private List<Task> tasks;

    public TaskManager(){
        this.tasks = loadTasks();
    }
    
    public List<Task> loadTasks(){
        List<Task> storedTasks = new ArrayList<>();

        if(!Files.exists(TASKS_JSON)){
            return new ArrayList<>();
        }

        try{
            String jsonContent = Files.readString(TASKS_JSON);
            if(jsonContent.strip().isEmpty()){
                return new ArrayList<>();
            }
            String[] taskList = jsonContent.replace("[", "")
            .replace("]", "").split("},");
            
            // System.out.println("Task List Length: " + taskList.length + " Content: " + taskList.toString());
            for (String taskJson : taskList){
                if(taskJson.strip().isEmpty()){
                    continue;
                }
                // System.out.println("Task Json: " + taskJson);
                taskJson = taskJson.strip();
                taskJson = taskJson + "}";
                storedTasks.add(Task.fromJson(taskJson, true));
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return storedTasks;
    }

    public void saveTasks(){
        StringBuilder sb = new StringBuilder();

        sb.append("[\n");
        for (int i = 0; i < tasks.size(); i++) {
            sb.append(tasks.get(i).toJson());
            if(i < tasks.size() - 1){
                sb.append(",\n");
            }
        }
        sb.append("\n]");

        String jsonContent = sb.toString();
        try{
            Files.writeString(TASKS_JSON, jsonContent);
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public void addTask(String description){
        Task newTask = new Task(description);
        // System.out.println(newTask.toString());
        tasks.add(newTask);
        saveTasks();
        System.out.println("Task added successfully(ID: " + newTask.getId() + ")");
    }

    private Optional<Task> findTask(String id){
        return tasks.stream().filter((task) -> task.getId() == Integer.parseInt(id)).findFirst();
    }

    public void updateTask(String id, String description){
        Task newTask = findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID: " + id + " not found"));

        newTask.updateDescription(description);
        saveTasks();
        System.out.println("Task with ID: " + id + " updated successfully");
    }

    public void deleteTask(String id){
        Task newTask = findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID: " + id + " not found"));
        tasks.remove(newTask);
        saveTasks();
        System.out.println("Task with ID: " + id + " deleted successfully");
    }

    public void markInProgress(String id){
        Task newTask = findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID: " + id + " not found"));
        newTask.markInProgress();
        saveTasks();
        System.out.println("Task with ID: " + id + " marked as In Progress");
    }

    public void markDone(String id){
        Task newTask = findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID: " + id + " not found"));
        newTask.markDone();
        saveTasks();
        System.out.println("Task with ID: " + id + " mark as Done");
    }

    public void listTask(String type){
        Boolean found = false;
        if(type.equals("done")){
            type = "Done";
        } else if (type.equals("in-progress")){
            type = "In Progress";
        } else if (type.equals("todo")){
            type = "Todo";
        }

        for (Task task : tasks){
            String status = task.geStatus().toString().strip();
            if(type.equals("All") || type.equals(status)){
                System.out.println(task.toString());
                found = true;
            }
        }
        if(!found){
            System.out.println("No task found with status: " + type);
        }
    }


}
