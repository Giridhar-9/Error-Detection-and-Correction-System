# User Manual

## Error Detection and Correction System

---

## 1. Introduction

This application is a client-server based system designed to demonstrate error detection and correction techniques used in computer networks. It supports multiple protocols and provides both Command Line Interface (CLI) and Graphical User Interface (GUI) modes for interaction.

---

## 2. System Requirements

* Java JDK 8 or above
* Windows / Linux / macOS
* Terminal / Command Prompt / PowerShell
* GUI support (required for GUI client)

---

## 3. Project Components

* **Server**: Processes incoming data and performs error detection and correction
* **CLI Client**: Allows interaction via terminal
* **GUI Client**: Provides a user-friendly graphical interface
* **Protocols**: Implements Parity, Checksum, CRC, and Hamming Code

---

## 4. How to Run the Application

### Step 1: Start the Server

Linux / macOS:

```bash
./runServer.sh
```

Windows:

```bash
.\runServer.bat
```

---

### Step 2: Start the Client

#### Option A: CLI Client

Linux / macOS:

```bash
./runClientCLI.sh
```

Windows:

```bash
.\runClientCLI.bat
```

---

#### Option B: GUI Client

Linux / macOS:

```bash
./runClientGui.sh
```

Windows:

```bash
.\runClientGui.bat
```

Note: The server must be running before starting any client.

---

## 5. Using the CLI Client

1. Enter binary data (only 0s and 1s)
2. Select a protocol:

   * 1: Parity Check
   * 2: Checksum
   * 3: CRC
   * 4: Hamming Code
   * 5: Exit
3. Choose whether to inject an error (y/n)
4. View the results displayed in the terminal:

   * Encoded data
   * Corrupted data (if error injected)
   * Server response (error detection/correction)

---

## 6. Using the GUI Client

1. Enter binary data in the input field
2. Select a protocol from the dropdown menu
3. (Optional) Enable "Inject Error"
4. Click **Send** to process the data
5. View results in the output area:

   * Original data
   * Encoded data
   * Corrupted data (if applicable)
   * Status
   * Corrected data
6. Click **Exit** to close the application

---

## 7. Input Guidelines

* Only binary input (0s and 1s) is allowed
* Empty input is not permitted
* Invalid inputs will be rejected with an error message

---

## 8. Output Description

* **Encoded Data**: Data after applying selected protocol
* **Corrupted Data**: Data after error injection (if enabled)
* **Status**:

  * No Error Detected
  * Error Detected
  * Error Detected and Corrected
* **Corrected Data**: Final corrected output (if applicable)

---

## 9. Troubleshooting

* **Connection refused error**: Ensure the server is running before starting the client
* **GUI not launching**: Ensure the system supports graphical applications
* **Invalid input error**: Enter only binary values

---

## 10. Notes

* Hamming Code supports both error detection and correction
* Other protocols primarily detect errors
* Error injection simulates real-world transmission errors

---