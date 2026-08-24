package com.example.slicceRouting.models;

/**
 * Represents a routing rule used to determine the destination of a message.
 */
public record Rule(
        int id,
        String from,
        String to,
        String destination,
        boolean enabled
) {
}