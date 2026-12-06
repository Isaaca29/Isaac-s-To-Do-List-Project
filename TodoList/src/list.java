import java.util.ArrayList;

public class list {

    static ArrayList<task> array = new ArrayList<>();
   
    public static task addTask(String taskName) {
       task Task = new task(taskName);
       return Task;
   } 

    public list() {
        array.add(list.addTask("Task 1"));
        array.add(list.addTask("Task 2"));
        array.add(list.addTask("Task 3"));
        array.add(list.addTask("Task 4"));
        

    }
    
    
    
}
