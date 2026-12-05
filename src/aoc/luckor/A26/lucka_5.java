package aoc.luckor.A26;

import aoc.Losning;
import aoc.misc.TriFunction;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static aoc.Util.intPow;
import static aoc.Util.splitta;
import static java.util.function.Function.identity;
import static java.util.regex.Pattern.compile;

public class lucka_5 extends Losning {
    public static Function<Integer, Integer> bkFunc = (Integer scr) -> {
        String scrStr = String.valueOf(scr);
        int len = scrStr.length();
        return len > 1 ? Integer.parseInt(scrStr.substring(0, scrStr.length() - 1)) : 0;
    };

    public enum MwOp {
        APPEND((scr, k) -> scr * 10 + k, compile("^\\[(\\d+)]$")),
        MULT(Math::multiplyExact, compile("^\\[\\*(\\d+)]$")),
        DIV(Math::divideExact, compile("^\\[/(\\d+)]$")),
        REP((scr, k, r) ->
            Integer.valueOf(
                String.valueOf(scr).replace(
                    String.valueOf(k),
                    String.valueOf(r))
            ), compile("^\\[(\\d+)->(\\d+)]$")),
        OCT((scr, k) -> Integer.parseInt(Integer.toString(scr, 8)), compile("\\[oct]")),
        BKSPACE((scr, k) -> {
            String scrStr = String.valueOf(scr);
            int len = scrStr.length();
            return len > 1 ? Integer.parseInt(scrStr.substring(0, scrStr.length() - 1)) : 0;
        }, compile("\\[bksp]"));

        private static final MwOp[] OPS = MwOp.values();

        public BiFunction<Integer, Integer, Integer> getBiFunc() {
            return biFunc;
        }

        public TriFunction<Integer, Integer, Integer, Integer> getTriFunc() {
            return triFunc;
        }

        private final BiFunction<Integer, Integer, Integer> biFunc;
        private final TriFunction<Integer, Integer, Integer, Integer> triFunc;
        private final Pattern pattern;

        MwOp(Pattern pattern, BiFunction<Integer, Integer, Integer> biFunc,  TriFunction<Integer, Integer, Integer, Integer> triFunc) {
            this.pattern = pattern;
            this.biFunc = biFunc;
            this.triFunc = triFunc;
        }

        MwOp(BiFunction<Integer, Integer, Integer> mwFunc, Pattern pattern) {
            this(pattern, mwFunc, null);
        }

        MwOp(TriFunction<Integer, Integer, Integer, Integer> triFunc, Pattern pattern) {
            this(pattern,null, triFunc);
        }

        static Function<Integer, Integer> decodeOp(String s) {
            Matcher m;
            for (MwOp mwOp : OPS) {
                m = mwOp.pattern.matcher(s);
                if (m.matches()) {
                    Integer bNum = m.groupCount() > 0 ? Integer.parseInt(m.group(1)) : 0;
                    if (mwOp == BKSPACE) {
                        return bkFunc;
                    }
                    if (m.groupCount() < 2 && mwOp.biFunc != null) {
                        return f -> mwOp.biFunc.apply(f, bNum);
                    }
                    if (m.groupCount() == 2 && mwOp.triFunc != null) {
                        Integer tNum = Integer.parseInt(m.group(2));
                        return f -> mwOp.triFunc.apply(f, bNum, tNum);
                    }
                }
            }
            throw new IllegalStateException();
        }
    }

    Set<Function<Integer, Integer>> bPad;
    Set<Integer> nabaraTal = new HashSet<>();

    void samlaKnappar() {
        String[] kRaw = splitta(input, " ");
        bPad = new HashSet<>(kRaw.length);
        for (String k : kRaw) {
           bPad.add(MwOp.decodeOp(k));
        }
    }

    protected void sammanstallNabara() {
        List<Function<Integer, Integer>> bPadList = bPad.stream().toList();
        Function<Integer, Integer>[][] bpMap = new Function[intPow(bPadList.size(), 3) + intPow(bPadList.size(), 2) + bPadList.size()][3];

        int mapIx = 0;
        for (Function<Integer, Integer> knapp : bPadList) {
            bpMap[mapIx++] = new Function[]{ knapp, identity(), identity() };
        }

        for (Function<Integer, Integer> knapp : bPadList) {
            for (Function<Integer, Integer> knapp2 : bPadList) {
                bpMap[mapIx++] = new Function[]{ knapp, knapp2, identity() };
            }
        }

        for (Function<Integer, Integer> knapp : bPadList) {
            for (Function<Integer, Integer> knapp2 : bPadList) {
                for (Function<Integer, Integer> knapp3 : bPadList) {
                    bpMap[mapIx++] = new Function[]{ knapp, knapp2, knapp3 };
                }
            }
        }

        for(int i = 0; i < mapIx; ++i) {
            Function<Integer, Integer>[] combo = bpMap[i];
            nabaraTal.add(combo[2].apply(combo[1].apply(combo[0].apply(0))));
        }
    }

    public String svar() {
        samlaKnappar();
        sammanstallNabara();
        return String.valueOf(nabaraTal.stream().mapToInt(Integer::intValue).sum());
    }
}
