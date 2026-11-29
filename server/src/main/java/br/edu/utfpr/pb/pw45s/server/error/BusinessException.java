package br.edu.utfpr.pb.pw45s.server.error;

public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
