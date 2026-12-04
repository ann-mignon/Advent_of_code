package aoc.luckor.A26;

import aoc.Losning;
import aoc.misc.CharGrid;

public class lucka_3b extends Losning {
    static class TradGridRot extends CharGrid {
        public TradGridRot (String txt) {
            super(txt);
        }

        boolean squareAt(int x, int y, int xz, int yz) {
            if (xz > 0 && yz >= 0 && x + xz < this.bredd && y + yz < this.hojd &&
                y + xz + yz < this.hojd && x - yz >= 0) {
                return  getCharAt(x, y) == '#' &&
                    getCharAt(x + xz, y + yz) == '#' &&
                    getCharAt(x + xz - yz, y + xz + yz) == '#' &&
                    getCharAt(x - yz, y + xz) == '#';
            }
            return false;
        }

        int countSquares() {
            int count = 0;
            for (int y = 0; y < this.hojd - 1; ++y) {
                for (int x = 0; x < this.bredd - 1; ++x) {
                    if (getCharAt(x, y) == '#') {
                        for (int zy = 0; zy < this.hojd - y; ++zy) {
                            for (int zx = 1; zx < this.bredd - x; ++zx) {
                                count += squareAt(x, y, zx, zy) ? 1 : 0;
                            }
                        }
                    }
                }
            }

            return count;
        }
    }

    public String svar() {
        return String.valueOf(
            new TradGridRot(input).countSquares()
        );
    }
}
