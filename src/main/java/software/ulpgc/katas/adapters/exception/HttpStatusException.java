package software.ulpgc.katas.adapters.exception;

import software.ulpgc.katas.ports.ServiceException;

public class HttpStatusException extends ServiceException {
    public HttpStatusException(int statusCode) {
        super("HTTP error: the service answered with status " + statusCode);
    }
}
