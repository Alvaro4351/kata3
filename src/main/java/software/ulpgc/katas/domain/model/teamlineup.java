package software.ulpgc.katas.domain.model;

import java.util.List;

public record teamlineup(String team, List<String> drivers) {
    public teamlineup {
        drivers = List.copyOf(drivers);
    }
}
