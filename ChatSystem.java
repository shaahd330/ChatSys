import java.util.ArrayList;

public class ChatSystem {

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Message> messages = new ArrayList<>();

    // Create User
    public void createUser(String name, String type) {
        users.add(new User(name, type));
        System.out.println("User created successfully!");
    }

    // Find User by name
    public User findUser(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }

    // Send Message
    public void sendMessage(String senderName, String receiverName, String content) {
        User sender = findUser(senderName);
        User receiver = findUser(receiverName);

        if (sender == null || receiver == null) {
            System.out.println("User not found!");
            return;
        }

        messages.add(new Message(sender, receiver, content));
        System.out.println("Message sent!");
    }

    // View Messages
    public void viewMessages(String username) {
        User user = findUser(username);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        System.out.println(username + " received:");

        for (Message m : messages) {
            if (m.getReceiver().getName().equalsIgnoreCase(username)) {
                System.out.println("From " + m.getSender().getName() + ": " + m.getContent());
            }
        }
    }

    // Broadcast Message
public void broadcastMessage(String senderName, String content) {
    User sender = findUser(senderName);

    if (sender == null) {
        System.out.println("Sender not found!");
        return;
    }

    
    if (!sender.getType().equalsIgnoreCase("Admin")) {
        System.out.println("Only Admin can broadcast messages!");
        return;
    }

    for (User u : users) {
        
        if (!u.getName().equalsIgnoreCase(senderName)) {
            messages.add(new Message(sender, u, content));
        }
    }

    System.out.println("Broadcast message sent to all users!");
}
}