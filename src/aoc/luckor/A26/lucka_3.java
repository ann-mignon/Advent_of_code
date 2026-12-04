package aoc.luckor.A26;

import aoc.Losning;
import aoc.misc.CharGrid;

import static java.lang.Math.min;

public class lucka_3 extends Losning {

    static class TradGrid extends CharGrid {

        public TradGrid(String txt) {
            super(txt);
        }

        boolean squareAt(int x, int y, int sz) {
            if (sz > 0 && x + sz < this.bredd && y + sz < this.hojd) {
                return getCharAt(x, y) == '#' && getCharAt(x + sz, y) == '#'
                    && getCharAt(x, y + sz) == '#' && getCharAt(x + sz, y + sz) == '#';
            }
            return false;
        }


        int countFlatSquares() {
            int count = 0;

            for (int y = 0; y < this.hojd - 1; ++y) {
                for (int x = 0; x < this.bredd - 1; ++x) {
                    if (getCharAt(x, y) == '#') {
                        for (int z = 1; z < min(this.hojd - y, this.bredd - x); ++z) {
                            count += squareAt(x, y, z) ? 1 : 0;
                        }
                    }
                }
            }

            return count;
        }
    }

    public String svar() {
        return String.valueOf(
            new TradGrid(input).countFlatSquares()
        );
    }
}
