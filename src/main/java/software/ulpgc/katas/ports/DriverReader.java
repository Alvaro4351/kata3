package software.ulpgc.katas.ports;

import software.ulpgc.katas.domain.model.Driver;

import java.util.List;

public interface DriverReader {
    List<Driver> read();
}
