package udp;

import java.io.*;
import java.net.*;

public class UDPClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 9090;
    private static final int BUFFER_SIZE = 1024;
    private static final int TIMEOUT = 5000; // 1 second

    public static void main(String[] args) {
        int numMessages = args.length > 0 ? Integer.parseInt(args[0]) : 100;

        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(TIMEOUT);
            InetAddress serverAddress = InetAddress.getByName(SERVER_HOST);

            // Handshake simulation
            sendMessage(socket, "SYN", serverAddress, SERVER_PORT);
            System.out.println("[CLIENT] SYN sent");

            String synAck = receiveMessage(socket);
            if ("SYN-ACK".equals(synAck)) {
                System.out.println("[CLIENT] SYN-ACK received");
                sendMessage(socket, "ACK", serverAddress, SERVER_PORT);
                System.out.println("[CLIENT] ACK sent - Connection established\n");
            }

            long startTime = System.nanoTime();
            int messagesLost = 0;

            // Send messages
            for (int i = 1; i <= numMessages; i++) {
                String message = "Message #" + i;
                sendMessage(socket, message, serverAddress, SERVER_PORT);

                try {
                    String response = receiveMessage(socket);

                    if (i % 50 == 0 || i == numMessages || i <= 5) {
                        System.out.println("[CLIENT] Sent: " + message);
                        System.out.println("[CLIENT] Response: " + response);
                    }
                } catch (SocketTimeoutException e) {
                    messagesLost++;
                    if (i % 50 == 0 || i == numMessages || i <= 5) {
                        System.out.println("[CLIENT] Message #" + i + " lost (timeout)");
                    }
                }
            }

            long endTime = System.nanoTime();
            long totalTime = (endTime - startTime) / 1_000_000;
            double avgTime = (double) totalTime / numMessages;
            double lossRate = (double) messagesLost / numMessages * 100;

            System.out.println("\n[CLIENT] Performance Metrics:");
            System.out.println("Total messages: " + numMessages);
            System.out.println("Total time: " + totalTime + " ms");
            System.out.println("Average time per message: " + String.format("%.4f", avgTime) + " ms");
            System.out.println("Messages lost: " + messagesLost + " (" + String.format("%.2f", lossRate) + "%)");

            // Connection termination
            System.out.println("\n[CLIENT] Initiating connection termination...");
            sendMessage(socket, "FIN", serverAddress, SERVER_PORT);
            System.out.println("[CLIENT] FIN sent");

            String ack = receiveMessage(socket);
            if ("ACK".equals(ack)) {
                System.out.println("[CLIENT] ACK received");
            }

            String fin = receiveMessage(socket);
            if ("FIN".equals(fin)) {
                System.out.println("[CLIENT] FIN received");
                sendMessage(socket, "FINAL-ACK", serverAddress, SERVER_PORT);
                System.out.println("[CLIENT] ACK sent - Connection closed");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void sendMessage(DatagramSocket socket, String message,
            InetAddress address, int port) throws IOException {
        byte[] buffer = message.getBytes();
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);
        socket.send(packet);
    }

    private static String receiveMessage(DatagramSocket socket) throws IOException {
        byte[] buffer = new byte[BUFFER_SIZE];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        return new String(packet.getData(), 0, packet.getLength());
    }
}
