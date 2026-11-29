package com.genshin.farmguide.persistence;

public class InvalidFarmingDataException extends RuntimeException {
    public InvalidFarmingDataException(String message) {
        super(message);
    }

    public InvalidFarmingDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
