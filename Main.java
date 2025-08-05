import java.util.LinkedHashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> users = new LinkedHashMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;
        int id;
        String name;

        while (true) {
            System.out.println("\n1. Create\n2. Read\n3. Update\n4. Delete\n5. List All\n0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1: 
                    System.out.print("Enter user ID: ");
                    id = scanner.nextInt();
                    //scanner.nextLine();
                    System.out.print("Enter user name: ");
                    name = scanner.nextLine();
                    users.put(id, name);
                    System.out.println("User added.");
                    break;

                case 2: // Read
                    System.out.print("Enter user ID to read: ");
                    id = scanner.nextInt();
                    if (users.containsKey(id)) {
                        System.out.println("User: " + users.get(id));
                    } else {
                        System.out.println("User not found.");
                    }
                    break;

                case 3: // Update
                    System.out.print("Enter user ID to update: ");
                    id = scanner.nextInt();
                    if (users.containsKey(id)) {
                        scanner.nextLine();
                        System.out.print("Enter new name: ");
                        name = scanner.nextLine();
                        users.put(id, name);
                        System.out.println("User updated.");
                    } else {
                        System.out.println("User not found.");
                    }
                    break;

                case 4: // Delete
                    System.out.print("Enter user ID to delete: ");
                    id = scanner.nextInt();
                    if (users.remove(id) != null) {
                        System.out.println("User deleted.");
                    } else {
                        System.out.println("User not found.");
                    }
                    break;

                case 5: // List all
                    System.out.println("All users:");
                    for (Integer userId : users.keySet()) {
                        System.out.println(userId + ": " + users.get(userId));
                    }
                    break;

                case 0: // Exit
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

