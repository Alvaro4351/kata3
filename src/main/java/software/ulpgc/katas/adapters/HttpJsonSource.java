package software.ulpgc.katas.adapters;

import software.ulpgc.katas.adapters.exception.ConnectionException;
import software.ulpgc.katas.adapters.exception.HttpStatusException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

public class HttpJsonSource implements JsonSource {
    private static final int OK = 200;
    private final HttpClient client;
    private final HttpRequest request;

    public HttpJsonSource(HttpClient client, URI uri, Duration timeout) {
        this.client = client;
        this.request = requestTo(uri, timeout);
    }

    @Override
    public String read() {
        return bodyOf(send());
    }

    private HttpRequest requestTo(URI uri, Duration timeout){
        return HttpRequest.newBuilder(uri)
                .timeout(timeout)
                .GET()
                .build();
    }

    private HttpResponse<String> send() {
        try{
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (HttpTimeoutException e) {
            throw new ConnectionException("the service took too long to answer", e);
        } catch (IOException e){
            throw new ConnectionException("could not reach " + request.uri(), e);
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
            throw new ConnectionException("the request was interrupted", e);
        }
    }

    private String bodyOf(HttpResponse<String> response) {
        if (response.statusCode() != OK){
            throw new HttpStatusException(response.statusCode());
        }
        return response.body();
    }
}
