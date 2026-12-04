package aoc.luckor.A26;

import java.nio.CharBuffer;
import java.util.stream.Collectors;

public class lucka_2b extends lucka_2 {

    public String svar() {
        char[] prg = input.trim().toCharArray();
        int[] rank = new int[]{ 5, 0, 1, 2, 3, 4 };

        char[] nyprg =
            CharBuffer.wrap(prg).chars().mapToObj(i -> (char) i)
                .sorted((c1, c2) -> rank[repStr.indexOf(c2)] - rank[repStr.indexOf(c1)])
                .map(String::valueOf).collect(Collectors.joining()).toCharArray();

        return String.valueOf(posAfterPrg(nyprg));
    }
}
