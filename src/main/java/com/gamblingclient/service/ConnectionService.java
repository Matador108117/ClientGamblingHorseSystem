package com.gamblingclient.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.InetSocketAddress;
import java.net.Socket;

import com.gamblingclient.config.AppConfig;

public class ConnectionService {

    private Socket socket;
    private PrintStream output;
    private BufferedReader input;

    public void connect() throws IOException {

        socket = new Socket();
        socket.setSoTimeout(AppConfig.getInt("server.timeout"));

        socket.connect(
                new InetSocketAddress(
                        AppConfig.get("server.ip"),
                        AppConfig.getInt("server.port")
                ),
                AppConfig.getInt("server.timeout")
        );

        output = new PrintStream(socket.getOutputStream());
        input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        System.out.println("Conexion establecida con el servidor");
    }

    public void send(String data) {
        output.println(data);
    }

    public String receive() throws IOException {
        return input.readLine();
    }

    public void close() {
        try {
            if (socket != null) socket.close();
        } catch (IOException ignored) {}
    }
}