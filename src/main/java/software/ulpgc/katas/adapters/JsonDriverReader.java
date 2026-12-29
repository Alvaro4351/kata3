package software.ulpgc.katas.adapters;

import software.ulpgc.katas.domain.model.Driver;
import software.ulpgc.katas.ports.DriverReader;

import java.util.List;

public class JsonDriverReader implements DriverReader {
    private final JsonSource source;
    private final DriverDeserializer deserializer;

    public JsonDriverReader(JsonSource source, DriverDeserializer deserializer) {
        this.source = source;
        this.deserializer = deserializer;
    }

    @Override
    public List<Driver> read() {
        return deserializer.deserialize(source.read());
    }
}
