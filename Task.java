/******************************
 * Name: Michael Winstead
 * Date: 11/1/2025
 * Assignment: SDC330 Week 4 project
 */
public class Task {
    private int ID;
    private String Title;
    private String Description;
    private String DueDate;
    private String Status;

    // Constructors
    public Task(String title, String description, String dueDate, String status) {
        Title = title;
        Description = description;
        DueDate = dueDate;
        Status = status;
    }

    public Task(int id, String title, String description, String dueDate, String status) {
        ID = id;
        Title = title;
        Description = description;
        DueDate = dueDate;
        Status = status;
    }

    // Getters and setters
    public int getId() { 
        return ID; 
    }

    public String getTitle() { 
        return Title; 
    }
    public void setTitle(String title) { 
        Title = title; 
    }

    public String getDescription() { 
        return Description; 
    }
    public void setDescription(String description) { 
        Description = description; 
    }

    public String getDueDate() { 
        return DueDate; 
    }
    public void setDueDate(String dueDate) { 
        DueDate = dueDate; 
    }

    public String getStatus() { 
        return Status; 
    }
    public void setStatus(String status) { 
        Status = status; 
    }

    @Override
    public String toString() {
        return ID + " | " + Title + " | " + DueDate + " | " + Status;
    }
}

