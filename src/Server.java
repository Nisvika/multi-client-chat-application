import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class Server {

    private static final int PORT = 5000;

    // Stores each connected username and its client handler.
    private static final ConcurrentHashMap<String, ClientHandler> clients =
            new ConcurrentHashMap<>();

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       MULTI-CLIENT CHAT SERVER");
        System.out.println("======================================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for clients...\n");

            while (true) {
                Socket clientSocket = serverSocket.accept();

                System.out.println("Connection received from "
                        + clientSocket.getInetAddress());

                ClientHandler handler = new ClientHandler(clientSocket);
                Thread clientThread = new Thread(handler);
                clientThread.start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    // Adds a username only if it is not already in use.
    private static boolean addClient(String username, ClientHandler handler) {
        return clients.putIfAbsent(username, handler) == null;
    }

    // Removes a registered client and informs the remaining users.
    private static void removeClient(String username, ClientHandler handler) {
        if (username != null && clients.remove(username, handler)) {
            System.out.println(username + " disconnected.");
            broadcast("SERVER", username + " has left the chat.");
        }
    }

    // Sends a message to every currently connected client.
    private static void broadcast(String sender, String message) {
        String formattedMessage = "[" + sender + "]: " + message;

        for (ClientHandler client : clients.values()) {
            client.sendMessage(formattedMessage);
        }

        System.out.println(formattedMessage);
    }

    // Returns a readable list of currently connected users.
    private static String getOnlineUsers() {
        List<String> usernames = new ArrayList<>(clients.keySet());
        Collections.sort(usernames);

        if (usernames.isEmpty()) {
            return "No users are currently online.";
        }

        return "Online users (" + usernames.size() + "): "
                + String.join(", ", usernames);
    }

    private static class ClientHandler implements Runnable {

        private final Socket socket;
        private PrintWriter output;
        private String username;
        private boolean registered = false;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {

            try {
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                output = new PrintWriter(socket.getOutputStream(), true);

                output.println("Enter your username (3-20 letters, numbers or underscores):");

                username = input.readLine();

                if (username == null) {
                    return;
                }

                username = username.trim();

                if (!username.matches("[a-zA-Z0-9_]{3,20}")) {
                    output.println("ERROR: Invalid username. Use 3-20 letters, numbers or underscores.");
                    return;
                }

                if (!addClient(username, this)) {
                    output.println("ERROR: Username already taken. Please reconnect with another username.");
                    return;
                }

                registered = true;

                output.println("Welcome, " + username + "!");
                output.println("Commands: /users to list online users, /quit to leave.");
                broadcast("SERVER", username + " joined the chat.");

                String message;

                while ((message = input.readLine()) != null) {
                    message = message.trim();

                    if (message.equalsIgnoreCase("/quit")) {
                        break;
                    }

                    if (message.equalsIgnoreCase("/users")) {
                        sendMessage(getOnlineUsers());
                        continue;
                    }

                    if (message.isEmpty()) {
                        continue;
                    }

                    broadcast(username, message);
                }

            } catch (IOException e) {
                if (registered) {
                    System.out.println("Connection lost for " + username + ".");
                }
            } finally {
                if (registered) {
                    removeClient(username, this);
                }

                try {
                    socket.close();
                } catch (IOException e) {
                    System.out.println("Could not close client connection.");
                }
            }
        }

        // Sends one message to this connected client.
        private void sendMessage(String message) {
            if (output != null) {
                output.println(message);
            }
        }
    }
}
