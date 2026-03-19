package com.gamblingclient.controller;

import com.gamblingclient.cli.ClientCLI;
import com.gamblingclient.service.ConnectionService;
import com.gamblingclient.strategy.AutomaticClientStrategy;
import com.gamblingclient.strategy.ClientStrategy;
import com.gamblingclient.strategy.ManualClientStrategy;

public class ClientController {

    private final ClientCLI cli = new ClientCLI();

    public void start() {

        boolean running = true;

        while (running) {

            int option = cli.showMenu();

            switch (option) {

                case 1 -> executeStrategy(new ManualClientStrategy());

                case 2 -> executeStrategy(new AutomaticClientStrategy());

                case 3 -> running = false;

                default -> System.out.println("Opcion invalida");
            }
        }
    }

    private void executeStrategy(ClientStrategy strategy) {

        ConnectionService service = new ConnectionService();

        try {
            service.connect();
            strategy.execute(service);
        } catch (Exception e) {
            System.out.println("Error en ejecucion: " + e.getMessage());
        } finally {
            service.close();
        }
    }
}