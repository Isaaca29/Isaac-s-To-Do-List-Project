public class App {
    public static void main(String[] args) throws Exception {
        //This will be the dashboard for now
        

        list List = new list();

        System.out.println("Daily Tasks: ");

        for (int i = 0; i < list.array.size(); i++) {
            System.out.println(list.array.get(i).taskName);
        }

        System.out.println("You have " + list.array.size() + " tasks.");

        
        
    }
    //public ArrayList<String> lists = new ArrayList<>();

}
