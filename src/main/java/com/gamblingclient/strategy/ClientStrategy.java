package com.gamblingclient.strategy;
import com.gamblingclient.service.ConnectionService;

public interface ClientStrategy {
    void execute(ConnectionService service) throws Exception;
}