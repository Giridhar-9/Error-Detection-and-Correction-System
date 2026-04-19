package client;

import common.dataPacket;
import common.constants;
import utils.errorInjector;
import protocols.*;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class clientMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Socket socket = new Socket(constants.HOST, constants.PORT);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            while (true) {
                // 2. Choose protocol
                System.out.println("\nChoose Protocol:");
                System.out.println("1. Parity Check");
                System.out.println("2. Checksum");
                System.out.println("3. CRC");
                System.out.println("4. Hamming Code");
                System.out.println("5. Exit");
                
                int choice = sc.nextInt();
                sc.nextLine();
                if (choice == 5) {
                    System.out.println("Exiting server.....");
                    dataPacket packet = new dataPacket(0);
                    out.writeObject(packet);
                    break;
                }
                
                // 1. Take input

                System.out.print("Enter binary data: ");
                String data = sc.nextLine();

                if (!isBinary(data)) {
                    System.out.println("Invalid input! Only binary data allowed.");
                    continue;
                }

                errorProtocol protocol = getProtocol(choice);

                if (protocol == null) {
                    System.out.println("Invalid choice!");
                    continue;
                }

                // 3. Encode data
                String encodedData = protocol.encode(data);
                System.out.println("Encoded Data: " + encodedData);
                System.out.print("Inject random error? (y/n): ");
                char inject = sc.next().charAt(0);

                if (inject == 'y' || inject == 'Y') {
                    encodedData = errorInjector.injectError(encodedData);
                    System.out.println("Corrupted Data: " + encodedData);
                }

                // 4. Create packet
                dataPacket packet = new dataPacket(
                        1,
                        data,
                        encodedData,
                        protocol.getClass().getSimpleName());

                // 6. Send packet
                out.writeObject(packet);
                out.flush();

                // 7. Receive response
                dataPacket response = (dataPacket) in.readObject();

                // 8. Display result
                System.out.println("\n--- Server Response ---");
                System.out.println("Received Data: " + response.getEncodedData());
                System.out.println("Status: " + response.getStatus());
                System.out.println("Corrected Data: " + response.getCorrectedData());

            }
            socket.close();
            System.out.println("Exited server successfully.");
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            sc.close();
        }
    }

    private static errorProtocol getProtocol(int choice) {
        switch (choice) {
            case 1:
                return new parityCheck();
            case 2:
                return new checksum();
            case 3:
                return new crc();
            case 4:
                return new hammingCode();
            default:
                return null;
        }
    }

    private static boolean isBinary(String data) {
        return data.matches("[01]+");
    }
}