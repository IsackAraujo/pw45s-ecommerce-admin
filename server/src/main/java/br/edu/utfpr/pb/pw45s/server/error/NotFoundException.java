package br.edu.utfpr.pb.pw45s.server.error;

public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
