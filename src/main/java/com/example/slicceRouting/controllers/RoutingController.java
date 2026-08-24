package com.example.slicceRouting.controllers;

import com.example.slicceRouting.models.Message;
import com.example.slicceRouting.models.Rule;
import com.example.slicceRouting.service.RuleMatcher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/routing")
public class RoutingController {

    private final List<Rule> rules;

    public RoutingController() {
        this.rules = List.of(
                new Rule(
                        10,
                        "+33123456789",
                        "*",
                        "smpp://gw-a",
                        false
                ),
                new Rule(
                        20,
                        "*",
                        "+3312*",
                        "smpp://gw-b",
                        true
                ),
                new Rule(
                        20,
                        "+441234*",
                        "*",
                        "http://api-c/sms",
                        true
                ),
                new Rule(
                        30,
                        "*",
                        "*",
                        "smpp://gw-default",
                        true
                ),
                new Rule(
                        5,
                        "+33999",
                        "+33888",
                        "http://api-vip/sms",
                        true
                )
        );
    }

    @PostMapping
    public ResponseEntity<String> routeMessage(@RequestBody Message message) {

        Optional<String> destination =
                RuleMatcher.route(rules, message);

        return ResponseEntity.ok(
                destination.orElse("NO ROUTE")
        );
    }
}