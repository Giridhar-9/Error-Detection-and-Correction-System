package server;

import common.constants;

import java.net.ServerSocket;
import java.net.Socket;

public class serverMain {

    public static void main(String[] args) {

        try {
            ServerSocket serverSocket = new ServerSocket(constants.PORT);
            System.out.println("Server started on port " + constants.PORT);
            System.out.println("Waiting for client...");

            while (true) {
                Socket clientSocket = serverSocket.accept();

                // Handle client in separate thread
                new clientHandler(clientSocket).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}