package com.example.slicceRouting.models;

/**
 * Represents an inbound message that needs to be routed.
 */
public record Message(
        String from,
        String to
) {
}