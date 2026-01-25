package Creational.Factory;

import java.util.Objects;

public class LogicsFactory {
    public static Logistics getLogistics(String mode) {
        if (Objects.equals(mode, "air")) {
            return new Air();
        } else if (Objects.equals(mode, "bus")) {
            return new Bus();
        } else {
            return new Train();
        }
    }
}
