package software.ulpgc.katas.domain;

import software.ulpgc.katas.domain.model.Driver;
import software.ulpgc.katas.domain.model.GridSummary;
import software.ulpgc.katas.domain.model.TeamLineup;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class TeamSummarizer {
    public GridSummary summarize(List<Driver> drivers) {
        return new GridSummary(drivers.size(), lineupsOf(drivers));
    }

    private List<TeamLineup> lineupsOf(List<Driver> drivers) {
        return namesByTeam(drivers).entrySet().stream()
                .map (entry -> new TeamLineup(entry.getKey(), entry.getValue()))
                .toList();
    }

    private Map<String, List<String>> namesByTeam(List<Driver> drivers) {
        return drivers.stream()
                .collect(groupingBy(Driver::team, TreeMap::new, mapping(Driver::name, toList())));
    }
}
