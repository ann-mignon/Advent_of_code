package aoc.luckor.A26;

import aoc.Losning;
import aoc.misc.Point;

import java.util.*;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static aoc.Util.*;

public class lucka_6 extends Losning {
    Pattern lampat = Pattern.compile("(\\d+)-(\\d+)(,)?([,\\d]*)");

    int dim;
    Map<Integer, Set<Integer>> fmap = new HashMap<>();
    Map<Integer, FaltLampa> lampFalt = new HashMap<>();

    static class FaltLampa {
        public final int id;

        FaltLampa(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }

        public Point pos = new Point();
    }

    FaltLampa byPos(Point p) {
        return lampFalt.values().stream().filter(fl -> fl.pos.equals(p)).findFirst().orElse(null);
    }

    void procLamp (String line) {
        Matcher m = lampat.matcher(line);
        if (m.find()) {
            int l1 = Integer.parseInt(m.group(1));
            int l2 = Integer.parseInt(m.group(2));

            fmap.putIfAbsent(l1, new HashSet<>());
            fmap.putIfAbsent(l2, new HashSet<>());
            fmap.get(l1).add(l2);
            fmap.get(l2).add(l1);
            if (m.groupCount() > 2 && !m.group(4).isEmpty()) {
                int[] more = toIntArray(splitta(m.group(4), ","));
                for (int lm : more) {
                    fmap.get(l1).add(lm);
                }
            }
        }
    }

    int ord(Point pos) {
        return pos.y * dim + pos.x;
    }

    Predicate<Map.Entry<Integer, Set<Integer>>> nextP =
        fe -> (fe.getValue().size() == 2 || fe.getValue().size() == 3) &&
            !lampFalt.containsKey(fe.getKey());

    Predicate<Map.Entry<Integer, Set<Integer>>> nextQ =
        fe -> fe.getValue().size() == 4 && !lampFalt.containsKey(fe.getKey());
    
    Optional<Integer> nastaRam(int lampId) {
        Set<Integer> sl = fmap.get(lampId);
        return fmap.entrySet().stream().filter(fl -> nextP.test(fl) && sl.contains(fl.getKey())).map(Map.Entry::getKey).findFirst();
    }
    
    Optional<Integer> nastaQ(int lampId, List<Integer> preY) {
        Set<Integer> sl = fmap.get(lampId);
        return fmap.entrySet().stream()
            .filter(fl -> nextQ.test(fl) && sl.contains(fl.getKey()) &&
                preY.stream().anyMatch(py -> fmap.get(fl.getKey()).contains(py))
            ).map(Map.Entry::getKey).findFirst();
    }

    List<Integer> getRad(int y) {
        return lampFalt.values().stream()
            .filter(fl -> fl.pos.y == y)
            .map(FaltLampa::getId).toList();
    }

    public FaltLampa fillFrame(FaltLampa curL, int until, Point dir) {
        FaltLampa next;
        while(lampFalt.size() < until) {
            next = null;
            Optional<Integer> nastaR = nastaRam(curL.id);
            if (nastaR.isPresent()) {
                next = new FaltLampa(nastaR.get());
                next.pos = curL.pos.add(dir);
            }
            if (next != null) {
                lampFalt.put(next.id, next);
                curL = next;
            }
        }
        return curL;
    }

    void trasslaUt() {
        Arrays.stream(inputLines).toList().forEach(this::procLamp);

        new HashSet<>(fmap.keySet()).forEach(fl ->
            fmap.get(fl).forEach(flm ->
                fmap.computeIfAbsent(flm, k -> new HashSet<>()).add(fl)
            )
        );

        dim = fmap.entrySet().stream()
                .filter(fe -> fe.getValue().size() == 3)
                .toList().size() / 4 + 2;

        int horn = fmap.entrySet().stream()
                .filter(fe -> fe.getValue().size() == 2)
                .mapToInt(Map.Entry::getKey).findFirst().getAsInt();

        FaltLampa next = new FaltLampa(horn);
        lampFalt.put(next.id, next);

        next = new FaltLampa(fmap.get(horn).iterator().next());
        next.pos.x = 1;
        lampFalt.put(next.id, next);

        next = fillFrame(next, dim, Point.VRIGHT);
        next = fillFrame(next, dim * 2 - 1, Point.VDOWN);
        next = fillFrame(next, dim * 3 - 2, Point.VLEFT);
               fillFrame(next, dim * 4 - 4, Point.VUP);

        Point nPos;
        Optional<Integer> nxId;
        List<Integer> preY;

        for (int y = 1; y < dim - 1; ++y) {
            next = byPos(new Point(0, y));
            while (next != null) {
                preY = getRad(y - 1);
                nxId = nastaQ(next.id, preY);
                nPos = next.pos.add(Point.VRIGHT);
                next = null;
                if (nxId.isPresent()) {
                    next = new FaltLampa(nxId.get());
                    next.pos = nPos;
                    lampFalt.put(next.id, next);
                }
            }
        }
    }

    public String svar() {
        trasslaUt();

        int mOrd = intPow(dim, 2) / 2;
        FaltLampa middle = lampFalt.values().stream()
            .filter(fl -> ord(fl.pos) == mOrd).findFirst().orElse(null);

        return String.valueOf(middle.id);
    }
}
