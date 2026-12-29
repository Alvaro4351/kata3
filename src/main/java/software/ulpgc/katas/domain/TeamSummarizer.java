package software.ulpgc.katas.domain;

import software.ulpgc.katas.domain.model.Driver;
import software.ulpgc.katas.domain.model.GridSummary;
import software.ulpgc.katas.domain.model.Teamlineup;

import java.util.*;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;


public class TeamSummarizer {
    public GridSummary summarize(List<Driver> drivers){
        return new GridSummary(drivers.size(), lineupsOf(drivers));
    }

    private List<Teamlineup> lineupsOf(List<Driver> drivers) {
        return acronymsByTeam(drivers).entrySet().stream()
                .map(entry -> new Teamlineup(entry.getKey(), entry.getValue()) )
                .toList();
    }

    private Map<String, List<String>> acronymsByTeam(List<Driver> drivers) {
        return drivers.stream()
                .collect(groupingBy(Driver::team, TreeMap::new, mapping(Driver::acronym, toList())));

    }
}
