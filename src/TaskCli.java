public class TaskCli {
    public static void main(String[] args) throws Exception {
        TaskManager taskManager = new TaskManager();

        if(args.length < 1){
            System.out.println("Write in the below format:\n TaskCli <command> [arguments]");
            return;
        }

        String command = args[0];

        switch (command) {
            case "add":
                if(args.length < 2){
                    System.out.println("Usage: add <description>");
                    return;
                }
                taskManager.addTask(args[1]);
                break;
            
            case "update":
                if(args.length < 3){
                    System.out.println("Usage: update <ID> <new Description>");
                    return;
                }
                taskManager.updateTask(args[1], args[2]);    
                break;   
            case "delete":
                if(args.length < 2){
                    System.out.println("Usage: delete <ID>");
                    return;
                }
                taskManager.deleteTask(args[1]);
                break;
            case "mark-in-progress":
                if(args.length < 2){
                    System.out.println("Usage: mark-in-progress <ID>");
                    return;
                }
                taskManager.markInProgress(args[1]);
                break;
            case "mark-done":
                if(args.length < 2){
                    System.out.println("Usage: mark-done <ID>");
                    return;
                }
                taskManager.markDone(args[1]);
                break;
            case "list":
                if(args.length == 1)
                    taskManager.listTask("All");
                else{
                    taskManager.listTask(args[1]);
                }
                break;
            default:
                System.out.println("Allowed command are:\n1. add\n2. update\n3. delete\n4. mark-in-progress\n5. mark-done\n6. list");
                break;
        }
    }
}
