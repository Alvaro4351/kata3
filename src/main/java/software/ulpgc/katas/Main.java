package software.ulpgc.katas;

import software.ulpgc.katas.adapters.GsonDriverDeserializer;
import software.ulpgc.katas.adapters.HttpJsonSource;
import software.ulpgc.katas.adapters.JsonDriverReader;
import software.ulpgc.katas.adapters.JsonSummaryWriter;
import software.ulpgc.katas.domain.TeamSummarizer;
import software.ulpgc.katas.domain.model.Driver;
import software.ulpgc.katas.domain.model.GridSummary;
import software.ulpgc.katas.ports.DriverReader;
import software.ulpgc.katas.ports.ServiceException;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class Main {
    private static final String DEFAULT_URL = "https://api.openf1.org/v1/drivers?session_key=9158";
    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final String SUMMARY_FILE = "summary.json";

    public static void main(String[] args) {
        try {
            List<Driver> drivers = driverReader(urlFrom(args)).read();
            GridSummary summary = new TeamSummarizer().summarize(drivers);
            save(summary);
            System.out.println("Summary saved in " + SUMMARY_FILE);
        } catch (ServiceException e) {
            System.err.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid URL: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Could not write the summary: " + e.getMessage());
        }
    }

    private static String urlFrom(String[] args) {
        return Arrays.stream(args)
                .findFirst()
                .orElse(DEFAULT_URL);
    }

    private static DriverReader driverReader(String url) {
        return new JsonDriverReader(
                new HttpJsonSource(HttpClient.newHttpClient(), URI.create(url), TIMEOUT),
                new GsonDriverDeserializer()
        );
    }

    private static void save(GridSummary summary) throws IOException {
        try (OutputStream output = new FileOutputStream(SUMMARY_FILE)) {
            new JsonSummaryWriter(output).write(summary);
        }
    }
}