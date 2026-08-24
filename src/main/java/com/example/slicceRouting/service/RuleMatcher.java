package com.example.slicceRouting.service;

import com.example.slicceRouting.models.Message;
import com.example.slicceRouting.models.Rule;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class RuleMatcher {

    private RuleMatcher() {
    }

    /**
     * Returns the destination of the first enabled rule (lowest id first)
     * whose from and to both match the message.
     *
     * @return destination if a rule matches, otherwise Optional.empty()
     */
    public static Optional<String> route(List<Rule> rules, Message message) {

        return rules.stream()
                .filter(rule -> rule.enabled())

                // Stream.sorted() is stable for ordered streams, so rules
                // with the same id retain their original relative order.
                .sorted(Comparator.comparingInt(rule -> rule.id()))

                .filter(rule ->
                        matches(rule.from(), message.from())
                                && matches(rule.to(), message.to())
                )

                .findFirst()
                .map(rule -> rule.destination());
    }

    /**
     * Matches a rule pattern against an actual message value.
     *
     * <ul>
     *   <li>{@code "*"} matches any value.</li>
     *   <li>A pattern ending with {@code "*"} is treated as a prefix match.</li>
     *   <li>All other patterns require an exact match.</li>
     * </ul>
     */
    static boolean matches(String pattern, String value) {

        if (pattern.equals("*")) {
            return true;
        }

        if (pattern.endsWith("*")) {
            String prefix = pattern.substring(0, pattern.length() - 1);
            return value.startsWith(prefix);
        }

        return pattern.equals(value);
    }
}