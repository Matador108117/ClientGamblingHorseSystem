package com.gamblingclient.cli;

import java.util.Scanner;

public class ClientCLI {

    private final Scanner scanner = new Scanner(System.in);

    public int showMenu() {

        System.out.println("\n==== CLIENTE SOCKET ====");
        System.out.println("1. Modo Manual");
        System.out.println("2. Modo Automatico");
        System.out.println("3. Salir");
        System.out.print("Seleccione opcion: ");

        return scanner.nextInt();
    }
}