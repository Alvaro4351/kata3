package software.ulpgc.katas.adapters.exception;

import software.ulpgc.katas.ports.ServiceException;

public class InvalidJsonException extends ServiceException {
    public InvalidJsonException(String message){
        super("Invalid JSON: " + message);
    }
}
