public class task {
    public String taskName;
    public boolean ticked = false;

    public task(String taskName) {
        this.taskName = taskName;
    }

    public void tickTask() {
        ticked = true;
        System.out.println("task Complete: " + ticked);
   } 
    
    
    
   
}


