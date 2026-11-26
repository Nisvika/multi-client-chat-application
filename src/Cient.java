import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    // Use 127.0.0.1 when the server and client run on the same computer.
    // For different computers on the same network, use the server computer's
    // local IPv4 address instead.
    private static final String SERVER_IP = "127.0.0.1";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("          CHAT CLIENT");
        System.out.println("======================================");

        try (
                Socket socket = new Socket(SERVER_IP, SERVER_PORT);
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connected to the chat server.");

            // This thread listens for server messages while the main thread
            // waits for the user to type messages.
            Thread receiver = new Thread(() -> {
                try {
                    String serverMessage;

                    while ((serverMessage = input.readLine()) != null) {
                        System.out.println("\n" + serverMessage);
                        System.out.print("> ");
                    }

                    System.out.println("\nServer connection closed.");

                } catch (IOException e) {
                    System.out.println("\nConnection to server was interrupted.");
                }
            });

            receiver.setDaemon(true);
            receiver.start();

            // The first line entered is sent as the username.
            // The server validates it and sends a welcome or error message.
            while (scanner.hasNextLine()) {
                String message = scanner.nextLine();
                output.println(message);

                if (message.trim().equalsIgnoreCase("/quit")) {
                    break;
                }
            }

            System.out.println("Client closed.");

        } catch (ConnectException e) {
            System.out.println("Could not connect to the server.");
            System.out.println("Make sure Server.java is running on port "
                    + SERVER_PORT + ".");

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
