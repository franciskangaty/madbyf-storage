package com.madbyf.storage.axon.replay;

/** Thrown when a processor cannot be replayed or does not exist. */
public class ReplayUnavailableException extends RuntimeException {

    public ReplayUnavailableException(String message) {
        super(message);
    }
}
