package com.yourname.expantacoords;

import java.util.ArrayList;
import java.util.List;

public class ExpantaNum implements Comparable<ExpantaNum> {
    public int sign;
    public final List<double[]> array;

    public static final double MAX_SAFE_INTEGER = 9007199254740991.0;

    public ExpantaNum(double val) {
        this.array = new ArrayList<>();
        if (val == 0 || Double.isNaN(val)) {
            this.sign = 0;
            this.array.add(new double[]{0, 0});
            return;
        }
        this.sign = val < 0 ? -1 : 1;
        this.array.add(new double[]{0, Math.abs(val)});
        normalize();
    }

    public ExpantaNum(int sign, List<double[]> layers) {
        this.sign = sign;
        this.array = new ArrayList<>();
        for (double[] pair : layers) {
            this.array.add(new double[]{pair[0], pair[1]});
        }
        normalize();
    }

    public static ExpantaNum parse(String input) {
        String s = input.trim().toLowerCase();
        if (s.equals("0") || s.isEmpty()) return new ExpantaNum(0);

        int sign = 1;
        if (s.startsWith("-")) {
            sign = -1;
            s = s.substring(1);
        }

        if (s.startsWith("10{") && s.contains("}")) {
            int close = s.indexOf('}');
            double arrows = Double.parseDouble(s.substring(3, close));
            double height = Double.parseDouble(s.substring(close + 1));
            List<double[]> list = new ArrayList<>();
            list.add(new double[]{0, 10});
            list.add(new double[]{arrows, height});
            return new ExpantaNum(sign, list);
        }

        if (s.startsWith("10^")) {
            int arrows = 0;
            int idx = 2;
            while (idx < s.length() && s.charAt(idx) == '^') {
                arrows++;
                idx++;
            }
            double height = Double.parseDouble(s.substring(idx));
            List<double[]> list = new ArrayList<>();
            list.add(new double[]{0, 10});
            list.add(new double[]{arrows, height});
            return new ExpantaNum(sign, list);
        }

        if (s.contains("e")) {
            String[] parts = s.split("e");
            double mantissa = parts[0].isEmpty() ? 1.0 : Double.parseDouble(parts[0]);
            double exp = Double.parseDouble(parts[1]);
            if (mantissa == 0) return new ExpantaNum(0);
            double totalLog10 = exp + Math.log10(Math.abs(mantissa));
            List<double[]> list = new ArrayList<>();
            list.add(new double[]{0, totalLog10});
            list.add(new double[]{1, 1});
            return new ExpantaNum(sign * (mantissa < 0 ? -1 : 1), list);
        }

        return new ExpantaNum(sign * Double.parseDouble(s));
    }

    private void normalize() {
        if (array.isEmpty()) {
            sign = 0;
            array.add(new double[]{0, 0});
            return;
        }
        double[] base = array.get(0);
        if (base[0] == 0 && base[1] > MAX_SAFE_INTEGER) {
            base[1] = Math.log10(base[1]);
            addLayer(1, 1);
        }
        for (int i = 0; i < array.size(); i++) {
            double[] entry = array.get(i);
            if (entry[0] == 1 && entry[1] > MAX_SAFE_INTEGER) {
                double towerHeight = entry[1];
                entry[1] = 1;
                addLayer(2, towerHeight);
            }
        }
    }

    private void addLayer(double arrows, double count) {
        for (double[] pair : array) {
            if (pair[0] == arrows) {
                pair[1] += count;
                return;
            }
        }
        array.add(new double[]{arrows, count});
    }

    public double toPhysicalDouble() {
        if (sign == 0) return 0.0;
        double[] top = array.get(array.size() - 1);
        double[] base = array.get(0);
        if (array.size() == 1 && top[0] == 0) {
            return sign * top[1];
        }
        if (top[0] == 1 && top[1] == 1 && base[1] <= 300.0) {
            return sign * Math.pow(10.0, base[1]);
        }
        return sign * 1.0e300;
    }

    public long toChunkSeedHash() {
        long hash = sign * 0x9E3779B97F4A7C15L;
        for (double[] pair : array) {
            hash ^= Double.doubleToLongBits(pair[0]) * 31L + Double.doubleToLongBits(pair[1]);
            hash = Long.rotateLeft(hash, 13) * 0xBF58476D1CE4E5B9L;
        }
        return hash;
    }

    @Override
    public String toString() {
        if (sign == 0) return "0";
        String prefix = sign < 0 ? "-" : "";
        double[] top = array.get(array.size() - 1);
        double[] base = array.get(0);

        if (array.size() == 1 && top[0] == 0) {
            return prefix + (top[1] == (long) top[1] ? String.valueOf((long) top[1]) : String.valueOf(top[1]));
        }
        if (top[0] == 1 && top[1] == 1) {
            return prefix + "1e" + (base[1] == (long) base[1] ? String.valueOf((long) base[1]) : String.format("%.4f", base[1]));
        }
        if (top[0] >= 2 && top[0] <= 5) {
            String arrows = "^".repeat((int) top[0]);
            return prefix + "10" + arrows + (long) top[1];
        }
        return prefix + "10{" + (long) top[0] + "}" + (long) top[1];
    }

    @Override
    public int compareTo(ExpantaNum o) {
        if (this.sign != o.sign) return Integer.compare(this.sign, o.sign);
        if (this.sign == 0) return 0;
        double[] topA = this.array.get(this.array.size() - 1);
        double[] topB = o.array.get(o.array.size() - 1);
        if (topA[0] != topB[0]) return Double.compare(topA[0], topB[0]) * this.sign;
        return Double.compare(topA[1], topB[1]) * this.sign;
    }
}
