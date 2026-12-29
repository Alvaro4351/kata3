package software.ulpgc.katas.domain.model;

import java.util.List;

public record TeamLineUp(String team, List<String> drivers) {
    public TeamLineUp{
        drivers = List.copyOf(drivers);
    }
}
