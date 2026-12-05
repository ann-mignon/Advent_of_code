package aoc;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import static java.lang.Math.multiplyExact;

public class Util {
    public static void putln(Object o) {
        System.out.println(o);
    }

    public static String[] splitta(String str, String delim) {
        List<String> ut = Arrays.stream(str.split(delim)).map(String::trim).toList();
        return ut.toArray(new String[0]);
    }

    public static String[] splitta_notrim(String str, String delim) {
        List<String> ut = Arrays.stream(str.split(delim)).toList();
        return ut.toArray(new String[0]);
    }

    public static int[] toIntArray(String[] strings) {
        return Arrays.stream(strings).mapToInt(Integer::valueOf).toArray();
    }
    
    public static String strFromCodeStream(IntStream charsI) {
        return new String(charsI.mapToObj(Character::toString)
                .collect(Collectors.joining())
                .toCharArray());
    }

    public static String strFromCodes(int[] chars) {
        return new String(toCharArray(chars));
    }

    public static char[] toCharArray(int[] charsI) {
        return strFromCodeStream(IntStream.of(charsI)).toCharArray();
    }

    public static char[] toCharArray(Character[] charBox) {
        return toCharArray(Arrays.stream(charBox).mapToInt(c -> c.charValue()).toArray());
    }

    public static int[] reverseIntArray(int[] array) {
        int[] rev = new int[array.length];
        int j = array.length;
        while (j-- > 0) {
            rev[j] = array[array.length - j - 1];
        }
        return rev;
    }

    public static int indexOfIntArray(int[] array, int value) {
        int i = 0;
        for (int v : array) {
            if(v == value) return i;
            ++i;
        }
        return -1;
    }

    public static IntStream toIntStream(String[] strings) {
        return Arrays.stream(strings).mapToInt(Integer::valueOf);
    }

    public static long[] toLongArray(String[] strings) {
        return toLongStream(strings).toArray();
    }

    public static LongStream toLongStream(String[] strings) {
        return Arrays.stream(strings).mapToLong(Long::valueOf);
    }

    public static List<Integer> toIntegerList(String[] strings) {
        return Arrays.stream(strings).map(Integer::parseInt).collect(Collectors.toList());
    }

    public static final char[] alphanum = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
                                          .toCharArray();

    static final long[] _pow10 = {
      1, 10, 100, 1000, 10000, 100000, 1000000,
      10000000, 100000000, 1000000000, 10000000000L,
      100000000000L,  1000000000000L,  10000000000000L,
      100000000000000L, 1000000000000000L, 10000000000000000L,
      100000000000000000L, 1000000000000000000L };

    public static long pow10(int n) { return _pow10[n]; }

    public static int intPow(int bas, int exp) {
        if (exp < 0) {
            throw new IllegalArgumentException();
        }
        switch (bas) {
            case 0:
                return (exp == 0) ? 1 : 0;
            case 1:
                return 1;
            case -1:
                return ((exp & 1) == 0) ? 1 : -1;
            case 2:
                return (exp < Integer.SIZE) ? (1 << exp) : 0;
            case -2:
                if (exp < Integer.SIZE) {
                    return ((exp & 1) == 0) ? (1 << exp) : -(1 << exp);
                } else {
                    return 0;
                }
            default:
        }
        for (int acc = 1; ; exp >>= 1) {
            switch (exp) {
                case 0:
                    return acc;
                case 1:
                    return bas * acc;
                default:
                    acc *= ((exp & 1) == 0) ? 1 : bas;
                    bas *= bas;
            }
        }
    }

    public static int bino(int t, int n) throws ArithmeticException {
        long bino = 1;
        int i = 1;
        n = Math.min(n, t - n);

        while (i <= n) {
            bino = multiplyExact(bino, t + 1 - i) / i++;
        }

        return (int) bino;
    }

    /**
     * Determine number of decimals of a positive int64
     * <p>
     * Adapted from an earlier version of the simple and useful
     * <code>Long.stringSize</code> method found in OpenJDK 8 source.
     * For anyone curious about this, an evolved version of it is found
     * in the OpenJDK codebase, link below.
     * @see <a href="https://github.com/openjdk/jdk/blob/jdk-27%2B19/src/java.base/share/classes/jdk/internal/util/DecimalDigits.java#L123-L136">DecimalDigits.java @ Github</a>
     * </p>
     * @param n long value (only positive integers)
     * @return int decimals
     *
     */
    public static int decimals(long n) {
        long t = 10; int i = 0;
        while (++i < 19) {
            if (t > n) return i;
            t *= 10;
        }
        return i;
    }

    /*
     * Strip the specified leading and trailing character,
     * inspired by Apache commons-lang
     */
    public static String strip(String s, char c) {
        return stripEnd(stripStart(s, c), c);
    }

    public static String stripStart(String s, char c) {
        int i = 0;
        while (i < s.length() && s.charAt(i) == c) {
            i++;
        }
        return s.substring(i);
    }

    public static String stripEnd(String s, char c) {
        int end = s.length();
        while (end > 0 && s.charAt(end - 1) == c) {
            end--;
        }
        return s.substring(0, end);
    }
}
