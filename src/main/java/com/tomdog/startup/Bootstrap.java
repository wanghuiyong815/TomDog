package com.tomdog.startup;

import com.tomdog.connector.HttpConnector;

public class Bootstrap {

    public static void main(String[] args) {
        System.out.println("TomDog is starting...");

        HttpConnector connector = new HttpConnector();
        connector.start();

        // Keep the main thread alive
        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}