package com.example.enigma;

import java.util.HashMap;
import java.util.Map;

public class Plugboard {
    private final Map<Integer, Integer> map = new HashMap<>();

    /**
     * Pairs format: space-separated pairs like "AB CD EF".
     * Non-letter chars ignored. Pairs with same letter more than once are ignored.
     */
    public Plugboard(String pairs) {
        if (pairs == null) return;
        boolean[] used = new boolean[26];
        String[] toks = pairs.toUpperCase().trim().split("\s+");
        for (String t : toks) {
            t = t.replaceAll("[^A-Z]", "");
            if (t.length() != 2) continue;
            int a = t.charAt(0) - 'A';
            int b = t.charAt(1) - 'A';
            if (a < 0 || a > 25 || b < 0 || b > 25) continue;
            if (a == b) continue;
            if (used[a] || used[b]) continue;
            used[a] = used[b] = true;
            map.put(a, b);
            map.put(b, a);
        }
    }

    public int swap(int c) {
        return map.getOrDefault(c, c);
    }
}
