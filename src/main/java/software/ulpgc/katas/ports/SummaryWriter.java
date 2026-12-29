package software.ulpgc.katas.ports;

import software.ulpgc.katas.domain.model.GridSummary;

import java.io.IOException;

public interface SummaryWriter {
    void write(GridSummary summary) throws IOException;
}
