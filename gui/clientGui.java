package gui;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import javax.swing.*;
import java.awt.Font;
import java.awt.Color;

import common.constants;
import common.dataPacket;
import protocols.*;
import utils.errorInjector;

public class clientGui {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Error Detection & Correction System");
        frame.setSize(500, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 245)); // light gray

        // Title
        JLabel title = new JLabel("Error Detection & Correction System", JLabel.CENTER);
        title.setBounds(30, 10, 420, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title);

        // Fonts
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        // Input Label
        JLabel inputLabel = new JLabel("Enter Binary Data:");
        inputLabel.setBounds(30, 60, 150, 25);
        inputLabel.setFont(labelFont);
        panel.add(inputLabel);

        // Input Field
        JTextField inputField = new JTextField();
        inputField.setBounds(180, 60, 200, 25);
        inputField.setFont(fieldFont);
        panel.add(inputField);

        // Protocol Label
        JLabel protocolLabel = new JLabel("Select Protocol:");
        protocolLabel.setBounds(30, 100, 150, 25);
        protocolLabel.setFont(labelFont);
        panel.add(protocolLabel);

        // Dropdown
        String[] displayProtocols = {
                "Parity Check",
                "Checksum",
                "CRC",
                "Hamming Code"
        };

        JComboBox<String> protocolBox = new JComboBox<>(displayProtocols);
        protocolBox.setBounds(180, 100, 200, 25);
        protocolBox.setFont(fieldFont);
        panel.add(protocolBox);

        // Error Checkbox
        JCheckBox errorBox = new JCheckBox("Inject Error");
        errorBox.setBounds(180, 135, 150, 25);
        errorBox.setBackground(panel.getBackground());
        panel.add(errorBox);

        // Send Button
        JButton sendButton = new JButton("Send");
        sendButton.setBounds(140, 175, 100, 30);
        sendButton.setFocusPainted(false);
        panel.add(sendButton);

        // Exit Button
        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(260, 175, 90, 30);
        exitButton.setFocusPainted(false);
        panel.add(exitButton);

        // Output Area
        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(fieldFont);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(30, 230, 420, 120);
        panel.add(scrollPane);

        // SEND BUTTON LOGIC
        sendButton.addActionListener(e -> {

            String data = inputField.getText();

            // Validation
            if (data.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Input cannot be empty!");
                return;
            }

            if (!isBinary(data)) {
                JOptionPane.showMessageDialog(frame, "Only binary data allowed!");
                return;
            }

            String displayProtocol = (String) protocolBox.getSelectedItem();
            String protocolName = mapProtocol(displayProtocol);

            try {
                // Select protocol
                errorProtocol protocol = getProtocol(protocolName);

                // Encode
                String encodedData = protocol.encode(data);
                String transmittedData = encodedData;

                if (errorBox.isSelected()) {
                    transmittedData = errorInjector.injectError(encodedData);
                }

                // Connect
                Socket socket = new Socket(constants.HOST, constants.PORT);

                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

                // Send packet
                dataPacket packet = new dataPacket(1, data, transmittedData, protocolName);
                out.writeObject(packet);
                out.flush();

                // Receive response
                dataPacket response = (dataPacket) in.readObject();

                // Display output
                outputArea.setText("");
                outputArea.append("Original Data: " + data + "\n");
                outputArea.append("Encoded Data: " + encodedData + "\n");

                if (errorBox.isSelected()) {
                    outputArea.append("Corrupted Data: " + transmittedData + "\n");
                }

                outputArea.append("Protocol: " + displayProtocol + "\n");
                outputArea.append("Status: " + response.getStatus() + "\n");
                outputArea.append("Corrected Data: " + response.getCorrectedData() + "\n");

                socket.close();

            } catch (Exception ex) {
                outputArea.setText("Error: " + ex.getMessage());
            }
        });

        // EXIT BUTTON LOGIC
        exitButton.addActionListener(e -> {
            try {
                Socket socket = new Socket(constants.HOST, constants.PORT);
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());

                dataPacket packet = new dataPacket(0);
                out.writeObject(packet);
                out.flush();

                socket.close();
            } catch (Exception ex) {
                // ignore
            }

            System.exit(0);
        });

        frame.add(panel);
        frame.setLocationRelativeTo(null); // center
        frame.setVisible(true);
    }

    // Mapping
    private static String mapProtocol(String displayName) {
        switch (displayName) {
            case "Parity Check":
                return "parityCheck";
            case "Checksum":
                return "checksum";
            case "CRC":
                return "crc";
            case "Hamming Code":
                return "hammingCode";
            default:
                return "";
        }
    }

    // Validation
    private static boolean isBinary(String data) {
        return data.matches("[01]+");
    }

    // Protocol selection
    private static errorProtocol getProtocol(String name) {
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