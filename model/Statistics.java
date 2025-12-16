package model;

import java.util.*;

public class Statistics {

    public static double mean(List<Integer> list) {
        int sum = 0;
        for (int x : list) sum += x;
        return sum / (double) list.size();
    }

    public static double median(List<Integer> list) {
        Collections.sort(list);
        int n = list.size();
        if (n % 2 == 0)
            return (list.get(n/2 - 1) + list.get(n/2)) / 2.0;
        else
            return list.get(n/2);
    }

    public static double stdDeviation(List<Integer> list) {
        double mean = mean(list);
        double sum = 0;
        for (int x : list) {
            sum += Math.pow(x - mean, 2);
        }
        return Math.sqrt(sum / list.size());
    }
}
