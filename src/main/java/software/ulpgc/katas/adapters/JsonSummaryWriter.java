package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import software.ulpgc.katas.domain.model.GridSummary;
import software.ulpgc.katas.ports.SummaryWriter;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class JsonSummaryWriter implements SummaryWriter {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final OutputStream output;

    public JsonSummaryWriter(OutputStream output) {
        this.output = output;
    }

    @Override
    public void write(GridSummary summary) throws IOException {
        output.write(bytesOf(gson.toJson(summary)));
    }

    private byte[] bytesOf(String json) {
        return json.getBytes(StandardCharsets.UTF_8);
    }
}
