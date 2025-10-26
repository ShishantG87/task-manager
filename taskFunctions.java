import java.io.*;
import java.util.*;

public class taskFunctions {
    private final ArrayList<Task> listOfTasks = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);
    private FileWriter writer;
    private File file;

   
    public void startProgram() {          // THIS IS TO READ THE .TXT DATA
        try {
            this.file = new File("tasks.txt");
            try (Scanner fileReader = new Scanner(this.file)) {
                while (fileReader.hasNextLine()) {
                    String line = fileReader.nextLine();
                    String[] parts = line.split("\\|");
                    
                    if (parts.length == 6) {
                        String taskId = parts[0];
                        String name = parts[1];
                        String date = parts[2];
                        String type = parts[3];
                        String description = parts[4];
                        boolean completed = Boolean.parseBoolean(parts[5]);
                        Task t = new Task(taskId, name, date, type, description, completed);
                        this.listOfTasks.add(t);
                    }
                }
            }
            System.out.println("Tasks loaded successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("No saved file found — starting fresh.");
        }
    }

    public void deleteTask(){
     System.out.println("\t\t--DELETE TASK---");
     while (true) { 
         String id = readNonEmptyInput("\t\tEnter ID of task to DELETE: ");
         for (Task t : this.listOfTasks) {
              if (t.getId().equals(id)) { 
                  this.listOfTasks.remove(t);
                  System.out.println("Task removed...");
                  break;
              }
         }
         String again = readNonEmptyInput("Delete another task? (y/n): ");
         if (again.equalsIgnoreCase("n")) {
              saveFile();
              break;
         }
      }
    }
    public void updateTask() {                 
     System.out.println("\t\t---UPDATE TASK---");
     String r = readNonEmptyInput("Exit? (y/n): ");
     if(r.equals("y")){
          return;
     }
     while (true) { 
         String id = readNonEmptyInput("\t\tEnter ID of task to UPDATE: ");
         for (Task t : this.listOfTasks) {
                            if (t.getId().equals(id)) {
                                System.out.println("\nWhat would you like to change?");
                                System.out.println("1. ID");
                                System.out.println("2. Task Name");
                                System.out.println("3. Due Date");
                                System.out.println("4. Task Type");
                                System.out.println("5. Description");
                                System.out.println("6. Completion Status");
                                String change = readNonEmptyInput("\n\nWhat would you like to change?: ");
                                switch (change) {
                                       case "1" -> {
                                           String newId = readNonEmptyInput("Enter new Task ID: ");
                                           t.setId(newId);
                                    }
                                       case "2" -> {
                                           String newName = readNonEmptyInput("Enter new Task Name: ");
                                           t.setName(newName);
                                    }
                                       case "3" -> {
                                           String newDate = readNonEmptyInput("Enter new Due Date: ");
                                           t.setDate(newDate);
                                    }
                                       case "4" -> {
                                           String newType = readNonEmptyInput("Enter new Task Type: ");
                                           t.setType(newType);
                                    }
                                       case "5" -> {
                                           String newDesc = readNonEmptyInput("Enter new Description: ");
                                           t.setDescription(newDesc);
                                    }
                                       case "6" -> {
                                           String newStatus = readNonEmptyInput("Mark as completed? (true/false): ");
                                           t.setDone(Boolean.parseBoolean(newStatus));
                                    }
                                       default -> System.out.println("Invalid option selected!");
                                }
                            }
                            break;
                        }
          String again = readNonEmptyInput("Update another task? (y/n): ");
          if (again.equalsIgnoreCase("n")) {
               saveFile();
               break;
               }
          }
    }
    public void saveFile() {   // SAVE FILE/OVERWRITE
        try {
            this.writer = new FileWriter("tasks.txt");
            for (Task t : this.listOfTasks) {
                this.writer.write(
                    t.getId() + "|" + 
                    t.getName() + "|" + 
                    t.getDate() + "|" + 
                    t.getType() + "|" +
                    t.getDescription() + "|" + 
                    t.isDone() + "\n"
                );
            }
            this.writer.close();
            System.out.println("Tasks saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }
    public void addTask() {
        while (true) { 
            try {
                System.out.println("Ok so get ready to add a task!\n");
                String taskId = readNonEmptyInput("Enter unique ID of task: ");
                String name = readNonEmptyInput("Enter name of task: ");
                String date = readNonEmptyInput("Enter due date: ");
                String taskType = readNonEmptyInput("Enter type of task: ");
                String description = readNonEmptyInput("Enter description of task: ");

                Task t = new Task(taskId, name, date, taskType, description, false);
                this.listOfTasks.add(t);

                String again = readNonEmptyInput("Add another task? (y/n): ");
                

                if (again.equalsIgnoreCase("n")) {
                    saveFile();
                    break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    private String readNonEmptyInput(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = this.sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            } else {
                System.out.println("Input cannot be empty! Please try again.\n");
            }
        }
    }
    public void displayTasks() {
        String choice = readNonEmptyInput("Do you want to display all or by id? (1 for search by id / 2 to display all): ");
        if (choice.equals("1")) {
            while (true) { 
                try {
                    String id = readNonEmptyInput("Enter ID of task: ");
                    for (Task t : this.listOfTasks) {
                        if (t.getId().equals(id)) {
                            t.displayInfo();
                            break;
                        }
                    }
                    System.out.println("Would you like to search another task? (y/n)");
                    String again = this.sc.nextLine();
                    if (again.equalsIgnoreCase("n")) {
                        break;
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } else {
            int count = 1;
            System.out.println("\t\t--- DISPLAYING TASKS ---\n\n");

            for (Task t : this.listOfTasks) {
                System.out.println("\tTask Number: " + count);
                t.displayInfo();
                count++;
                if (count < this.listOfTasks.size()) {
                    String again = readNonEmptyInput("Would you like to see next task? (y/n)");
                    if (again.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            }
        }
    }
    public void closeScanner() {
        this.sc.close();
    }
}
