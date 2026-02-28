package com.techmonks.blogs.infrastructure.exception;

public class FeatureNotEnabledException extends RuntimeException {
    public FeatureNotEnabledException(String message) {
        super(message);
    }
}
