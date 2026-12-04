package aoc.luckor.A26;

import aoc.Losning;

public class lucka_2 extends Losning {

    static String repStr = "roygbv";
    static char[] repStrA = repStr.toCharArray();

    char charAtPos(int i) {
        return repStrA[i % repStrA.length];
    }

    int nextPosForChar(char c, int curPos) {
        int ix1 = repStr.indexOf(charAtPos(curPos));
        int ix2 = repStr.indexOf(c);

        return ix1 >= ix2 ? (repStrA.length - ix1) + ix2 : ix2 - ix1;
    }

    protected int posAfterPrg(char[] prg) {
        int curPos = 0;
        for (char c : prg) {
            curPos += nextPosForChar(c, curPos);
        }
        return curPos;
    }

    public String svar() {
        return String.valueOf(posAfterPrg(input.trim().toCharArray()));
    }
}
