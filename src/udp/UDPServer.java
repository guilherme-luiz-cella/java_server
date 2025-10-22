package udp;

import java.io.*;
import java.net.*;

public class UDPServer {

    private static final int PORT = 9090;
    private static final int BUFFER_SIZE = 1024;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("[SERVER] UDP Server started on port " + PORT);
            System.out.println("[SERVER] Waiting for clients...\n");

            byte[] buffer = new byte[BUFFER_SIZE];
            int messageCount = 0;

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                InetAddress clientAddress = packet.getAddress();
                int clientPort = packet.getPort();

                // Handshake simulation
                if (message.equals("SYN")) {
                    System.out.println("[SERVER] SYN received from " + clientAddress);
                    String response = "SYN-ACK";
                    DatagramPacket responsePacket = new DatagramPacket(
                            response.getBytes(), response.length(), clientAddress, clientPort);
                    socket.send(responsePacket);
                    System.out.println("[SERVER] SYN-ACK sent\n");
                    continue;
                }

                if (message.equals("ACK")) {
                    System.out.println("[SERVER] ACK received - Connection established\n");
                    continue;
                }

                // Connection termination
                if (message.equals("FIN")) {
                    System.out.println("\n[SERVER] FIN received");
                    String ackResponse = "ACK";
                    socket.send(new DatagramPacket(ackResponse.getBytes(),
                            ackResponse.length(), clientAddress, clientPort));
                    System.out.println("[SERVER] ACK sent");

                    String finResponse = "FIN";
                    socket.send(new DatagramPacket(finResponse.getBytes(),
                            finResponse.length(), clientAddress, clientPort));
                    System.out.println("[SERVER] FIN sent");
                    System.out.println("[SERVER] Total messages received: " + messageCount + "\n");
                    messageCount = 0;
                    continue;
                }

                if (message.equals("FINAL-ACK")) {
                    System.out.println("[SERVER] ACK received - Connection closed\n");
                    continue;
                }

                // Regular message
                messageCount++;
                String response = "Message received: " + message;
                DatagramPacket responsePacket = new DatagramPacket(
                        response.getBytes(), response.length(), clientAddress, clientPort);
                socket.send(responsePacket);

                if (messageCount % 50 == 0 || messageCount <= 5) {
                    System.out.println("[SERVER] Received: " + message);
                    System.out.println("[SERVER] Sent: " + response);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
