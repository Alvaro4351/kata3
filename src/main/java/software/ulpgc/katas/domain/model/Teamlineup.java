package software.ulpgc.katas.domain.model;

import java.util.List;

public record Teamlineup(String team, List<String> drivers) {
    public Teamlineup {
        drivers = List.copyOf(drivers);
    }
}
