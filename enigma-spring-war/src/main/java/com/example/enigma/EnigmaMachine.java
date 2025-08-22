package com.example.enigma;

public class EnigmaMachine {
    private final Rotor r1; // rightmost
    private final Rotor r2;
    private final Rotor r3; // leftmost
    private final Reflector reflector;
    private final Plugboard plugboard;

    public EnigmaMachine(Rotor r1, Rotor r2, Rotor r3, Reflector reflector, Plugboard plugboard) {
        this.r1 = r1;
        this.r2 = r2;
        this.r3 = r3;
        this.reflector = reflector;
        this.plugboard = plugboard == null ? new Plugboard(null) : plugboard;
    }

    private void stepWithDoubleStepping() {
        // Historical Enigma stepping
        boolean middleAtNotch = r2.atNotch();
        boolean rightAtNotch = r1.atNotch();

        if (middleAtNotch) {
            r2.step();
            r3.step();
        }
        if (rightAtNotch) {
            r2.step();
        }
        r1.step();
    }

    public char encodeChar(char ch) {
        if (ch < 'A' || ch > 'Z') return ch;

        stepWithDoubleStepping();

        int c = ch - 'A';
        // plugboard in
        c = plugboard.swap(c);

        // forward through rotors (right -> left)
        c = r1.forward(c);
        c = r2.forward(c);
        c = r3.forward(c);
        // reflector
        c = reflector.reflect(c);
        // backward through rotors (left -> right)
        c = r3.backward(c);
        c = r2.backward(c);
        c = r1.backward(c);

        // plugboard out
        c = plugboard.swap(c);

        return (char) ('A' + c);
    }

    public String process(String text) {
        StringBuilder sb = new StringBuilder();
        for (char ch : text.toUpperCase().toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                sb.append(encodeChar(ch));
            } else {
                sb.append(ch); // keep spaces/punctuation unchanged
            }
        }
        return sb.toString();
    }
}
