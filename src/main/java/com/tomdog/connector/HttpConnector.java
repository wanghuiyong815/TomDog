package com.tomdog.connector;

import com.tomdog.core.Connector;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class HttpConnector implements Connector, Runnable {

    private boolean stopped;
    private final int port = 8080;

    @Override
    public void start() {
        System.out.println("HTTP Connector starting...");
        Thread thread = new Thread(this);
        thread.start();
    }

    @Override
    public void stop() {
        System.out.println("HTTP Connector stopping...");
        stopped = true;
    }

    @Override
    public void run() {
        ServerSocket serverSocket;
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("TomDog listening on port: " + port);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        while (!stopped) {
            try {
                Socket socket = serverSocket.accept();
                // For now, just print a message. We will handle requests later.
                System.out.println("Accepted connection from: " + socket.getInetAddress());
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        try {
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}