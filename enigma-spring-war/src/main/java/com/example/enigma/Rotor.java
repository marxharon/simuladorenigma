package com.example.enigma;

public class Rotor {
    private final String wiring; // 26-letter permutation uppercase A-Z
    private final int[] inverse; // inverse mapping
    private final int notch; // position (0..25) where turnover occurs when rotor is at this window letter
    private int position; // 0..25, current rotational offset

    public Rotor(String wiring, int startPosition, char notchLetter) {
        if (wiring == null || wiring.length() != 26) {
            throw new IllegalArgumentException("Wiring must be 26 characters A-Z");
        }
        this.wiring = wiring.toUpperCase();
        this.inverse = new int[26];
        for (int i = 0; i < 26; i++) {
            int out = this.wiring.charAt(i) - 'A';
            this.inverse[out] = i;
        }
        this.position = Math.floorMod(startPosition, 26);
        char n = Character.toUpperCase(notchLetter);
        if (n < 'A' || n > 'Z') n = 'Z'; // default safe notch
        this.notch = n - 'A';
    }

    public int getPosition() {
        return position;
    }

    public void step() {
        position = (position + 1) % 26;
    }

    public boolean atNotch() {
        // Notch compares current *window* letter (i.e., position) to notch value
        return position == notch;
    }

    // forward pass: from right to left
    public int forward(int c) {
        int shifted = (c + position) % 26;
        int mapped = wiring.charAt(shifted) - 'A';
        return (mapped - position + 26) % 26;
    }

    // backward pass: from left to right (inverse mapping)
    public int backward(int c) {
        int shifted = (c + position) % 26;
        int idx = inverse[shifted];
        int out = (idx - position + 26) % 26;
        return out;
    }
}
