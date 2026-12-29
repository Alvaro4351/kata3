package software.ulpgc.katas.domain.model;

import java.util.List;

public record GridSummary(int totalDrivers, List<Teamlineup> teams) {
    public GridSummary{
        teams = List.copyOf(teams);
    }
}
