import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ChatSystem system = new ChatSystem();

        while (true) {
            System.out.println("\n1. Create User");
            System.out.println("2. Send Message");
            System.out.println("3. View Messages");
            System.out.println("4. Broadcast Message");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter type (Admin/Regular): ");
                String type = sc.nextLine();

                system.createUser(name, type);

            } else if (choice == 2) {
                System.out.print("Sender: ");
                String sender = sc.nextLine();

                System.out.print("Receiver: ");
                String receiver = sc.nextLine();

                System.out.print("Message: ");
                String msg = sc.nextLine();

                system.sendMessage(sender, receiver, msg);

            } else if (choice == 3) {
                System.out.print("Enter username: ");
                String user = sc.nextLine();

                system.viewMessages(user);

            } else if (choice == 4) {
                System.out.print("Enter Admin name: ");
                String sender = sc.nextLine();

                System.out.print("Enter message: ");
                String msg = sc.nextLine();

                system.broadcastMessage(sender, msg);
            }

            else if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            }
        }

        sc.close();
    }
}