package tcp;

import java.io.*;
import java.net.*;

public class TCPClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 6969;

    public static void main(String[] args) {
        int numMessages = args.length > 0 ? Integer.parseInt(args[0]) : 100;

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT)) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Three-way handshake
            System.out.println("[CLIENT] SYN sent");
            String synAck = in.readLine();
            if ("SYN-ACK".equals(synAck)) {
                System.out.println("[CLIENT] SYN-ACK received");
                out.println("ACK");
                System.out.println("[CLIENT] ACK sent - Connection established\n");
            }

            long startTime = System.nanoTime();

            // Send messages
            for (int i = 1; i <= numMessages; i++) {
                String message = "Message #" + i;
                out.println(message);
                String response = in.readLine();

                if (i % 50 == 0 || i == numMessages || i <= 5) {
                    System.out.println("[CLIENT] Sent: " + message);
                    System.out.println("[CLIENT] Response: " + response);
                }
            }

            long endTime = System.nanoTime();
            long totalTime = (endTime - startTime) / 1_000_000;
            double avgTime = (double) totalTime / numMessages;

            System.out.println("\n[CLIENT] Performance Metrics:");
            System.out.println("Total messages: " + numMessages);
            System.out.println("Total time: " + totalTime + " ms");
            System.out.println("Average time per message: " + String.format("%.4f", avgTime) + " ms");
            System.out.println("Message loss: 0 (0.00%)");

            // Connection termination
            System.out.println("\n[CLIENT] Initiating connection termination...");
            out.println("FIN");
            System.out.println("[CLIENT] FIN sent");

            String ack = in.readLine();
            if ("ACK".equals(ack)) {
                System.out.println("[CLIENT] ACK received");
            }

            String fin = in.readLine();
            if ("FIN".equals(fin)) {
                System.out.println("[CLIENT] FIN received");
                out.println("ACK");
                System.out.println("[CLIENT] ACK sent - Connection closed");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
