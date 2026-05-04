package com.autocare.service.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Component
public class OrderNoGenerator {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final String PREFIX = "WO";
    private static final String SEPARATOR = "-";

    private final ConcurrentHashMap<String, AtomicInteger> sequenceMap = new ConcurrentHashMap<>();
    private volatile String currentDate = "";

    public synchronized String generate(String workshopCode) {
        String today = LocalDate.now().format(DATE_FORMATTER);

        if (!today.equals(currentDate)) {
            currentDate = today;
            sequenceMap.clear();
        }

        String key = workshopCode + SEPARATOR + today;
        AtomicInteger sequence = sequenceMap.computeIfAbsent(key, k -> new AtomicInteger(0));
        int seq = sequence.incrementAndGet();

        return String.format("%s%s%s%s%s%04d",
                PREFIX, SEPARATOR,
                workshopCode.toUpperCase(), SEPARATOR,
                today, seq);
    }

    public synchronized void reset() {
        sequenceMap.clear();
        currentDate = "";
    }
}
