package software.ulpgc.katas.domain.model;

import java.util.List;

public record TeamLineup(String team, List<String> drivers) {
    public TeamLineup{
        drivers = List.copyOf(drivers);
    }
}
