package test;

import protocols.*;

public class protocolTest {

    public static void main(String[] args) {

        String data = "1011";

        errorProtocol[] protocols = {
                new parityCheck(),
                new checksum(),
                new crc(),
                new hammingCode()
        };

        String[] names = {
                "Parity Check",
                "Checksum",
                "CRC",
                "Hamming Code"
        };

        for (int i = 0; i < protocols.length; i++) {

            System.out.println("\n==============================");
            System.out.println("Testing: " + names[i]);
            System.out.println("==============================");

            errorProtocol p = protocols[i];

            // Encode
            String encoded = p.encode(data);
            System.out.println("Original Data: " + data);
            System.out.println("Encoded Data : " + encoded);

            // Inject error manually
            String corrupted = flipBit(encoded, 2);
            System.out.println("Corrupted Data: " + corrupted);

            // Detect
            boolean valid = p.detect(corrupted);
            System.out.println("Error Detected: " + !valid);

            // Correct (if possible)
            if (p.canCorrect()) {
                String corrected = p.correct(corrupted);
                System.out.println("Corrected Data: " + corrected);
            } else {
                System.out.println("Correction not supported");
            }
        }
    }

    // Utility to flip a bit
    private static String flipBit(String data, int pos) {
        char[] arr = data.toCharArray();

        if (pos >= 0 && pos < arr.length) {
            arr[pos] = (arr[pos] == '0') ? '1' : '0';
        }

        return new String(arr);
    }
}