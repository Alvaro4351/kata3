package software.ulpgc.katas.adapters.exception;

import software.ulpgc.katas.ports.ServiceException;

public class ConnectionException extends ServiceException {
    protected ConnectionException(String message, Throwable cause) {
        super("Connection error: " + message, cause);
    }
}
