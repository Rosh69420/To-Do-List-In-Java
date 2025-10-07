import java.util.ArrayList;
import java.util.Scanner;

class Task{
    String description;
    boolean isDone;

    Task(String description){
        this.description = description;
    }
}
public class Main {
    public static void addTask(Scanner sc){
        String task;
        System.out.print("Enter your task: ");
        task = sc.nextLine();
        Task t = new Task(task);
        taskList.add(t);
    }
    public static void viewTasks(){
        for (int i = 0; i < taskList.size(); i++){
            Task t = taskList.get(i);
            System.out.println((i+1) + ". " + t.description + " [" + (t.isDone ? "Done" : "Not Done") + "]");
        }
    }

    public static void markDone(Scanner sc){
        System.out.print("Enter Task Number To Mark As Done: ");
        int taskNumber = sc.nextInt()-1;
        Task t = taskList.get(taskNumber);
        if(t.isDone){
            System.out.println("Already marked as done");
        }
        else{
            t.isDone = true;
            System.out.println("Marked As Done Completed");
        }
    }
    public static void removeTask(Scanner sc){
        System.out.print("Enter The Task Number To Delete: ");
        int taskNumber = sc.nextInt() - 1;
        Task t = taskList.get(taskNumber);
        taskList.remove(taskNumber);
        System.out.println("Removed task  " + t.description);
    }


    static ArrayList<Task> taskList = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("------------------------------");
        System.out.println("         T0-DO-LIST           ");
        System.out.println("------------------------------");


        while(true){
            System.out.println("----------------------");
            System.out.println("1. Add Task.");
            System.out.println("2. View Task.");
            System.out.println("3. Mark As Done.");
            System.out.println("4. Remove Task.");
            System.out.println("5. Exit.");
            System.out.println("----------------------");
            int n = sc.nextInt();
            sc.nextLine();

            switch (n){
                case 1:
                    addTask(sc);
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    markDone(sc);
                    break;
                case 4:
                    removeTask(sc);
                    break;
                case 5:
                    System.out.println("Exiting The Program!!");
                    return;
                default:
                    System.out.println("Invalid Input!!");
                    break;

            }

        }
    }
}