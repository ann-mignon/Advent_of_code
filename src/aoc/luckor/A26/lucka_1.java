package aoc.luckor.A26;

import aoc.Losning;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static aoc.Util.toIntegerList;

public class lucka_1 extends Losning {
    protected List<Integer> getSorted() {
        List<Integer> numbers = toIntegerList(inputLines);
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : numbers) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        return map.entrySet().stream()
            .sorted(Comparator.comparingInt(Map.Entry::getValue))
            .map(Map.Entry::getKey).toList();
    }

    public String svar() {
        List<Integer> sorted = getSorted().reversed();

        return String.format("%d", sorted.get(0) * sorted.get(1) * sorted.get(2));
    }
}
