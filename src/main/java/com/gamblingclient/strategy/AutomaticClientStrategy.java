package com.gamblingclient.strategy;

import java.text.DecimalFormat;

import com.gamblingclient.config.AppConfig;
import com.gamblingclient.service.ConnectionService;

public class AutomaticClientStrategy implements ClientStrategy {

    @Override
    public void execute(ConnectionService service) throws Exception {

        int packets = AppConfig.getInt("client.packets");
        int delay = AppConfig.getInt("client.delay.ms");

        DecimalFormat df = new DecimalFormat("#####.##");

        for (int i = 0; i < packets; i++) {

            double temperatura = Math.round((Math.random() * 40 + 16) * 100.0) / 100.0;
            int humedad = (int)(Math.random() * 100);
            double co2 = Math.round((Math.random() * 200 + 50000) * 100.0) / 100.0;

            String data = "$Temp|" + df.format(temperatura) +
                    "#Hum|" + humedad +
                    "%#Co2|" + df.format(co2) + "$";

            service.send(data);

            System.out.println("Cliente: " + data);
            System.out.println(service.receive());

            Thread.sleep(delay);
        }

        service.send("bye");
    }
}