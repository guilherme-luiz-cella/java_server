

public class PerformanceComparison {

    public static void main(String[] args) {
        int[] messageCounts = {100, 200, 300, 400, 500};

        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("     TCP vs UDP PERFORMANCE COMPARISON");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        System.out.println("NOTE: Make sure both TCP and UDP servers are running!");
        System.out.println("  - TCP Server: java -cp bin tcp.TCPServer");
        System.out.println("  - UDP Server: java -cp bin udp.UDPServer\n");

        for (int count : messageCounts) {
            System.out.println("─────────────────────────────────────────────────────────");
            System.out.println("Testing with " + count + " messages:");
            System.out.println("─────────────────────────────────────────────────────────");

            // Run TCP test
            System.out.println("\n[TCP TEST]");
            runTest("tcp.TCPClient", count);

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Run UDP test
            System.out.println("\n[UDP TEST]");
            runTest("udp.UDPClient", count);

            System.out.println("\n");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("COMPARISON SUMMARY:");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("TCP Characteristics:");
        System.out.println("  ✓ Reliable delivery (0% message loss)");
        System.out.println("  ✓ Connection-oriented (handshake required)");
        System.out.println("  ✓ Ordered delivery");
        System.out.println("  ✗ Slower due to overhead");
        System.out.println("  ✗ More resource intensive\n");

        System.out.println("UDP Characteristics:");
        System.out.println("  ✓ Faster transmission");
        System.out.println("  ✓ Lower overhead");
        System.out.println("  ✓ Suitable for real-time applications");
        System.out.println("  ✗ No guaranteed delivery");
        System.out.println("  ✗ Packets may arrive out of order");
        System.out.println("═══════════════════════════════════════════════════════════");
    }

    private static void runTest(String className, int messageCount) {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp", "bin", className, String.valueOf(messageCount));
            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
