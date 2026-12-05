package aoc.luckor.A26;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class lucka_5b extends lucka_5 {

    static final int MAX = 9999;
    int bas;

    boolean[] excluded = new boolean[MAX + 1];
    int[][][] revMap;
    byte[][] revCount;

    List<Function<Integer, Integer>> bpList;

    void collectRevMap() {
        int i, j, k;
        for (i = 0; i <= MAX; ++i) {
            revMap[i] = new int[bas][16];
            for(j = 0; j <= MAX; ++j) {
                for(k = 0; k < bas; ++k) {
                    if (bpList.get(k).apply(j) == i) {
                        revMap[i][k][revCount[i][k]++] = j;
                    }
                }
            }
        }
    }

    static final byte NIL = 0, ZERO = 1, FAILS = 2;
    byte[] checkStates = new byte[MAX + 1];
    int[] radKo = new int[MAX + 1]; // rad-kö
    int[] visited = new int[MAX + 1];
    int radFlagga = 0;

    boolean zeroLeaf(int curRow) {
        if (curRow == 0) return true;
        if (checkStates[curRow] != NIL) {
            return checkStates[curRow] == ZERO;
        }

        int flagga = ++radFlagga;
        int curr, head = 0, tail = 0;

        radKo[tail++] = curRow;
        visited[curRow] = flagga;

        while (head < tail) {
            curr = radKo[head++];

            for (int j = 0; j < bas; ++j) {
                for (int c = 0; c < revCount[curr][j]; ++c) {
                    int next = revMap[curr][j][c];

                    if (next == 0 || checkStates[next] == ZERO) {
                        checkStates[curRow] = ZERO;
                        return true;
                    }
                    if (checkStates[next] == FAILS || visited[next] == flagga) {
                        continue;
                    }

                    visited[next] = flagga;
                    radKo[tail++] = next;
                }
            }
        }

        for (int k = 0; k < tail; ++k) {
            checkStates[radKo[k]] = FAILS;
        }

        return false;
    }


    protected void sammanstallNabara() {
        bpList = bPad.stream().toList();
        bas = bpList.size();
        revMap   = new int[MAX + 1][bas][16];
        revCount = new byte[MAX + 1][bas];

        collectRevMap();

        for (int i = 1; i <= MAX; ++i) {
            excluded[i] = !zeroLeaf(i);
        }

        nabaraTal = IntStream.range(1, MAX + 1).filter(i -> !excluded[i]).boxed().collect(Collectors.toSet());
    }
}
