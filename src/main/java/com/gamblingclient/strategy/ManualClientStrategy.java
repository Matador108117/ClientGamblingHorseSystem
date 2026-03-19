package com.gamblingclient.strategy;

import com.gamblingclient.service.ConnectionService;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ManualClientStrategy implements ClientStrategy {

    @Override
    public void execute(ConnectionService service) throws Exception {

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        boolean running = true;

        while (running) {
            System.out.print(">> ");
            String line = input.readLine();

            service.send(line);
            String response = service.receive();

            if ("bye".equalsIgnoreCase(line)) {
                running = false;
            }

            System.out.println(response);
        }
    }
}