package com.practice.adv.ch10.trace;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class TraceRecorder {

    private final List<String> events = Collections.synchronizedList(new ArrayList<>());

    public void add(String event) {
        events.add(event);
    }

    public List<String> events() {
        return new ArrayList<>(events);
    }

    public void clear() {
        events.clear();
    }
}
