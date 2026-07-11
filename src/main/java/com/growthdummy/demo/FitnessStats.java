package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class FitnessStats {

    private FitnessStats() {
    }

    public static int count(List<Fitness> items) {
        return items == null ? 0 : items.size();
    }
}
