/******************************
 * Name: Michael Winstead
 * Date: 11/1/2025
 * Assignment: SDC330 Week 4 project
 */
public class App {
    public static void main(String[] args) {
        DatabaseManager.initializeDatabase();
        TaskDAO dao = new TaskDAO();

        // Add tasks
        dao.addTask(new Task("Finish Project", "Complete the course project", "2025-11-10", "Pending"));
        dao.addTask(new Task("Read Chapter 5", "Review database concepts", "2025-11-05", "In Progress"));

        // Display all tasks
        System.out.println("All Tasks:");
        for (Task t : dao.getAllTasks()) {
            System.out.println(t);
        }

        // Update a task
        Task update = new Task(1, "Finish Project", "Submit project on time", "2025-11-09", "Completed");
        dao.updateTask(update);

        // Delete a task
        dao.deleteTask(2);

        System.out.println("\nUpdated Task List:");
        for (Task t : dao.getAllTasks()) {
            System.out.println(t);
        }
    }
}

