package Creational.Factory;

import java.util.Objects;

public class LogisticsService {
    public LogisticsService() {
    }
    public void send(String mode) {
       Logistics logistics = LogicsFactory.getLogistics(mode);
       logistics.send();
    }
}
