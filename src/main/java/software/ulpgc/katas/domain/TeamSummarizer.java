package software.ulpgc.katas.domain;

import software.ulpgc.katas.domain.model.Driver;
import software.ulpgc.katas.domain.model.GridSummary;
import software.ulpgc.katas.domain.model.TeamLineUp;

import java.util.*;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;


public class TeamSummarizer {
    public GridSummary summarize(List<Driver> drivers){
        return new GridSummary(drivers.size(), lineupsOf(drivers));
    }

    private List<TeamLineUp> lineupsOf(List<Driver> drivers) {
        return namesByTeam(drivers).entrySet().stream()
                .map(entry -> new TeamLineUp(entry.getKey(), entry.getValue()) )
                .toList();
    }

    private Map<String, List<String>> namesByTeam(List<Driver> drivers) {
        return drivers.stream()
                .collect(groupingBy(Driver::name, TreeMap::new, mapping(Driver::acronym, toList())));

    }
}
