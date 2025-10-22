package tcp;

import java.io.*;
import java.net.*;

public class TCPServer {

    private static final int PORT = 6969;
    private static int messageCount = 0;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("[SERVER] TCP Server started on port " + PORT);
            System.out.println("[SERVER] Waiting for clients...\n");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket clientSocket) {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            // Three-way handshake simulation
            System.out.println("[SERVER] SYN received from " + clientSocket.getInetAddress());
            out.println("SYN-ACK");
            System.out.println("[SERVER] SYN-ACK sent");

            String ack = in.readLine();
            if ("ACK".equals(ack)) {
                System.out.println("[SERVER] ACK received - Connection established\n");
            }

            // Message exchange
            String message;
            int localMessageCount = 0;
            while ((message = in.readLine()) != null) {
                if (message.startsWith("FIN")) {
                    break;
                }
                localMessageCount++;
                String response = "Message received: " + message;
                out.println(response);

                if (localMessageCount % 50 == 0 || localMessageCount <= 5) {
                    System.out.println("[SERVER] Received: " + message);
                    System.out.println("[SERVER] Sent: " + response);
                }
            }

            // Connection termination (FIN → ACK → FIN → ACK)
            System.out.println("\n[SERVER] FIN received from client");
            out.println("ACK");
            System.out.println("[SERVER] ACK sent");

            out.println("FIN");
            System.out.println("[SERVER] FIN sent");

            String finalAck = in.readLine();
            if ("ACK".equals(finalAck)) {
                System.out.println("[SERVER] ACK received - Connection closed");
                System.out.println("[SERVER] Total messages received: " + localMessageCount + "\n");
            }

            clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
