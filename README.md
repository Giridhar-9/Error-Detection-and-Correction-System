# Error Detection and Correction System

A client-server based application that demonstrates various error detection and correction techniques used in computer networks. The system supports both CLI and GUI clients and simulates real-world data transmission with optional error injection.

---

## Features

* Supports multiple error detection/correction protocols:

  * Parity Check
  * Checksum
  * Cyclic Redundancy Check (CRC)
  * Hamming Code (with error correction)
* Client-server architecture using Java sockets
* GUI-based client using Java Swing
* CLI-based client for terminal interaction
* Random error injection for simulation
* Step-by-step processing and clear output display
* Cross-platform execution using `.sh` and `.bat` scripts

---

## Project Structure

```id="9x6p1y"
error-detection-and-correction-system/
│
├── client/
│   └── clientMain.java
│
├── server/
│   ├── serverMain.java
│   └── clientHandler.java
│
├── gui/
│   └── clientGui.java
│
├── protocols/
│   ├── errorProtocol.java
│   ├── parityCheck.java
│   ├── checksum.java
│   ├── crc.java
│   └── hammingCode.java
│
├── common/
│   ├── dataPacket.java
│   └── constants.java
│
├── utils/
│   └── errorInjector.java
│
├── runServer.sh
├── runClientCLI.sh
├── runClientGui.sh
├── runServer.bat
├── runClientCLI.bat
├── runClientGui.bat
│
└── README.md
```

---

## Requirements

* Java JDK 8 or above
* Terminal / Command Prompt / PowerShell
* GUI support for Swing applications (for GUI client)

---

## How to Run

### Run Server

Linux / macOS:

```id="s7h4nt"
./runServer.sh
```

Windows (PowerShell):

```id="k3xqj0"
.\runServer.bat
```

---

### Run CLI Client

Linux / macOS:

```id="8y7l3h"
./runClientCLI.sh
```

Windows:

```id="q1w9mv"
.\runClientCLI.bat
```

---

### Run GUI Client

Linux / macOS:

```id="w5b0nh"
./runClientGui.sh
```

Windows:

```id="2zcsd7"
.\runClientGui.bat
```

Note: GUI requires a graphical environment and may not work in headless systems.

---

## Working Flow

1. User enters binary data
2. Selects a protocol
3. Data is encoded using the selected protocol
4. Optional error is injected
5. Data is sent to the server
6. Server detects and corrects errors (if possible)
7. Result is sent back to the client
8. Output is displayed to the user

---

## Example

```id="1v9xkz"
Input: 1011
Protocol: Hamming Code
Error Injection: Yes

Encoded Data: 0110010000110
Corrupted Data: 0110010000100

Server Output:
Error Detected and Corrected
Corrected Data: 0110010000110
```

---

## Concepts Covered

* Error detection techniques
* Error correction using Hamming Code
* Client-server communication using sockets

---

## Conclusion

This project demonstrates the practical implementation of error detection and correction techniques in a client-server environment. By integrating multiple protocols and providing both CLI and GUI interfaces, the system offers a clear understanding of how data integrity is maintained during transmission. The inclusion of error injection further helps in visualizing how different algorithms respond to transmission errors, making the project both educational and functional.

---
