package aoc.luckor.A26;

import aoc.Losning;

import java.util.Arrays;

import static aoc.Util.strip;

public class lucka_4 extends Losning {

    boolean validMult(boolean[] sieve, int n) {
        for (int i = n; i < sieve.length; i += n) {
            if (sieve[i]) {
                return false;
            }
        }
        return true;
    }

    int minPeriod(String streckkod) {
        String lineIn = strip(streckkod, '?');
        int slen = lineIn.length(), cur = 1, m = 1;
        boolean[] sieve = new boolean[slen + 1];

        for (int i = 0; i < slen; ++i) {
            for (int j = i + 1; j < slen; ++j) {
                if (lineIn.charAt(i) != '?' && lineIn.charAt(j) != '?' &&
                    lineIn.charAt(j) != lineIn.charAt(i)) {
                    sieve[j - i] = true;
                }
            }
        }

        for(; m <= slen; ++m) {
            if (validMult(sieve, m)) {
                cur = m;
                break;
            }
        }

        return cur;
    }

    public String svar() {
        int[] total = new int[inputLines.length];
        int k = 0;

        for (String line : inputLines) {
            total[k++] = minPeriod(line);
        }

        return String.valueOf(Arrays.stream(total).sum());
    }
}
