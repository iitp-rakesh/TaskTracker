import java.lang.module.ModuleDescriptor.Builder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Task {
    private static int lastId = 0;
    private int Id;
    private String description;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private static DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public Task(String description) {
        this.Id = ++lastId;
        this.description = description;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public int getId(){
        return this.Id;
    }

    public Status geStatus(){
        return this.status;
    }

    public void markInProgress(){
        this.status = Status.IN_PROGRESS;
    }

    public void markDone(){
        this.status = Status.DONE;
    }

    @Override
    public String toString() {
        return "Task [Id=" + Id + ", description=" + description + ", status=" + status + ", createdAt=" + createdAt
                + ", updatedAt=" + updatedAt + "]";
    }

    public void updateDescription(String newDescription){
        this.description = newDescription;
    }

    public String toJson(){
        return "{\"id\":\"" + Id + "\", \"description\":\"" + description.strip() + "\", \"status\":\"" + status.toString() +
                "\", \"createdAt\":\"" + createdAt.format(formatter) + "\", \"updatedAt\":\"" + updatedAt.format(formatter) + "\"}";
    }

    public static Task fromJson(String json, Boolean first) {
        json = json.replace("{", "").replace("}", "").replace("\"", "");
        String[] json1 = json.split(",");

        if(json1.length == 0){
            throw new IllegalArgumentException("No task found");
        }

        String idStr = json1[0].split(":")[1].strip();
        String description = json1[1].split(":")[1].strip();
        String statusStr = json1[2].split(":")[1].strip();
        String createdAtStr = json1[3].split("[a-z]:")[1].strip();
        String updatedAtStr = json1[4].split("[a-z]:")[1].strip();

        int id = Integer.parseInt(idStr);
        Status status = Status.valueOf(statusStr.toUpperCase().replace(" ","_"));
        LocalDateTime createAt = LocalDateTime.parse(createdAtStr);
        LocalDateTime updatedAt = LocalDateTime.parse(updatedAtStr);

        // System.out.println("Last ID: " + lastId + " ID: " + id);
        if (id > lastId && first) {
            lastId = id - 1;
        }

        Task newTask = new Task(description);
        newTask.Id = id;
        newTask.status = status;
        newTask.createdAt = createAt;
        newTask.updatedAt = updatedAt;

        return newTask;
    }

}