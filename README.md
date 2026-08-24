# slicceAssessment
Haan bhai. Spring Boot version ke according README ko **simple, professional aur assessment-focused** rakhte hain. Unhone ~150 words bola hai, toh unnecessary Spring Boot details se README ko lengthy nahi karenge.

# Slicce Routing Exercise

A Spring Boot application that determines the destination of an incoming message using a configurable set of routing rules.

## Approach

The incoming message contains `from` and `to` metadata. The application evaluates these values against the routing rules in ascending order of `id`. Disabled rules are skipped. A rule matches only when both its `from` and `to` patterns match the message.

A standalone `*` matches any value, while a trailing `*` represents a prefix match, for example `+3312*` matches values beginning with `+3312`. The destination of the first matching rule is returned. If no rule matches, the application returns `Optional.empty()`.

For troubleshooting incorrect routing, I would first identify a specific incorrectly routed message from the application logs and inspect its `from`, `to`, selected destination, and applicable rules. I would then verify rule priority, enabled status, and matching behaviour. Finally, I would compare the rules loaded by the application with the configured rules file.

## Assumptions

* Rules are evaluated by ascending `id`.
* Duplicate IDs retain their original order.
* `*` is supported as a standalone wildcard and as a trailing prefix wildcard.
* No matching rule means no destination.
* Rules are hard-coded for this assessment.
