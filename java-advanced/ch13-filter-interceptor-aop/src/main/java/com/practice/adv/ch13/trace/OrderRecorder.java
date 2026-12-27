package com.practice.adv.ch13.trace;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class OrderRecorder {

    private final List<String> steps = Collections.synchronizedList(new ArrayList<>());

    public void add(String step) {
        steps.add(step);
    }

    public List<String> steps() {
        return new ArrayList<>(steps);
    }

    public void clear() {
        steps.clear();
    }
}
