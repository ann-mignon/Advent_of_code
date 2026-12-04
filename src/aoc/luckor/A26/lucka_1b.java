package aoc.luckor.A26;

import java.util.List;

public class lucka_1b extends lucka_1 {

    public String svar() {
        List<Integer> sorted = getSorted();
        return String.format("%d", sorted.get(0) * sorted.get(1) * sorted.get(2));
    }
}
