package com.example.enigma;

public class Reflector {
    private final String wiring;

    public Reflector(String wiring) {
        if (wiring == null || wiring.length() != 26) {
            throw new IllegalArgumentException("Reflector wiring must be 26 letters.");
        }
        this.wiring = wiring.toUpperCase();
    }

    public int reflect(int c) {
        return wiring.charAt(c) - 'A';
    }
}
