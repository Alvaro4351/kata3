package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import software.ulpgc.katas.adapters.exception.InvalidJsonException;
import software.ulpgc.katas.domain.model.Driver;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class GsonDriverDeserializer implements DriverDeserializer{

    private final Gson gson = new Gson();


    @Override
    public List<Driver> deserialize(String json) {
        return deserialize(parse(json));
    }

    private DriverDTO[] parse(String json) {
        try{
            return required(gson.fromJson(json, DriverDTO[].class), "response");
        } catch (JsonParseException e){
            throw new InvalidJsonException("the response is not a list of drivers", e);
        }
    }

    private List<Driver> deserialize(DriverDTO[] dtos){
        return Arrays.stream(dtos)
                .map(dto -> toDriver(required(dto, "driver")))
                .toList();
    }

    private Driver toDriver(DriverDTO dto) {
        return new Driver(
                required(dto.fullName(), "full_name"),
                required(dto.nameAcronym(), "name_acronym"),
                required(dto.teamName(),"team_name")
        );
    }

    private <T> T required(T value, String name) {
        return Optional.ofNullable(value)
                .orElseThrow(() -> new InvalidJsonException("'" + name + "' is missing"));
    }
}
