package software.ulpgc.katas.adapters;

import software.ulpgc.katas.domain.model.Driver;

import java.util.List;

public interface DriverDeserializer {
    List<Driver> deserialize(String json);
}
