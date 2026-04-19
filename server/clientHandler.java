package server;

import common.dataPacket;
import protocols.*;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class clientHandler extends Thread {

    private Socket socket;

    public clientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            System.out.println("\n==============================");
            System.out.println(" Client Connected");
            System.out.println("==============================");

            while (true) {

                // Step 1: Read packet
                dataPacket packet = (dataPacket) in.readObject();

                int dataType = packet.getDatatype();

                if (dataType == 0) {
                    System.out.println("[INFO] Client requested disconnect");
                    break;
                }

                String protocolType = packet.getProtocolType();
                String receivedData = packet.getEncodedData();

                System.out.println("\n[Step 1] Received Data: " + receivedData);
                System.out.println("[Step 2] Protocol Selected: " + protocolType);

                errorProtocol protocol = getProtocol(protocolType);

                if (protocol == null) {
                    System.out.println("[Error] Invalid protocol!");
                    packet.setStatus("Invalid Protocol");
                    out.writeObject(packet);
                    continue;
                }

                // Step 3: Detect
                System.out.println("[Step 3] Detecting error...");
                boolean isValid = protocol.detect(receivedData);

                if (protocol instanceof hammingCode) {
                    hammingCode h = (hammingCode) protocol;
                    int errorPos = h.getErrorPositionPublic(receivedData);

                    if (errorPos == 0) {
                        System.out.println("Hamming: No error position detected");
                    } else {
                        System.out.println("Hamming: Error at bit position -> " + errorPos);
                    }
                }

                if (protocol instanceof crc) {
                    crc c = (crc) protocol;
                    String remainder = c.getRemainderPublic(receivedData);
                    System.out.println("CRC: Remainder -> " + remainder);
                }

                // Step 4 & 5
                if (isValid) {
                    System.out.println("[Step 4] No error detected");

                    packet.setStatus("No Error");
                    packet.setCorrectedData(receivedData);

                } else {

                    System.out.println("[Step 4] Error detected!");

                    if (protocol.canCorrect()) {

                        System.out.println("[Step 5] Attempting correction...");
                        String corrected = protocol.correct(receivedData);

                        System.out.println("[Step 6] Corrected Data: " + corrected);

                        packet.setStatus("Error Detected and Corrected");
                        packet.setCorrectedData(corrected);

                    } else {

                        System.out.println("[Step 5] Correction not supported");

                        packet.setStatus("Error Detected (No Correction)");
                        packet.setCorrectedData("N/A");
                    }
                }

                // Step 6: Send response
                System.out.println("[Step 7] Sending response...\n");

                out.writeObject(packet);
                out.flush();
            }

            socket.close();
            System.out.println("Client disconnected.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Select protocol based on name
    private errorProtocol getProtocol(String name) {

        if (name.equals("parityCheck"))
            return new parityCheck();
        if (name.equals("checksum"))
            return new checksum();
        if (name.equals("crc"))
            return new crc();
        if (name.equals("hammingCode"))
            return new hammingCode();

        return null;
    }
}