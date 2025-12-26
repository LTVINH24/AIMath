package com.example.AIMath.shared.helper;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RandomUtils {
    public  <T> List<T> pickRandom(List<T> source, int limit) {
        if (source == null || source.isEmpty()) {
            return Collections.emptyList();
        }

        if (source.size() <= limit) {
            return new ArrayList<>(source);
        }

        List<T> copy = new ArrayList<>(source);
        Collections.shuffle(copy);
        return new ArrayList<>(copy.subList(0, limit));
    }
}
