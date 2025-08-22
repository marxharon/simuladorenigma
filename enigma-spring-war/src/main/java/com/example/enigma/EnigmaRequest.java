package com.example.enigma;

public class EnigmaRequest {
    private String rotor1 = "EKMFLGDQVZNTOWYHXUSPAIBRCJ"; // defaults (Rotor I)
    private String rotor2 = "AJDKSIRUXBLHWTMCQGZNPYFVOE"; // (Rotor II)
    private String rotor3 = "BDFHJLCPRTXVZNYEIWGAKMUSQO"; // (Rotor III)
    private String start1 = "A";
    private String start2 = "A";
    private String start3 = "A";
    private String notch1 = "Q"; // I notch at Q
    private String notch2 = "E"; // II notch at E
    private String notch3 = "V"; // III notch at V
    private String reflector = "B";
    private String plugboard = ""; // e.g., "AB CD EF"
    private String inputText = "";
    private String outputText = "";

    public String getRotor1() { return rotor1; }
    public void setRotor1(String rotor1) { this.rotor1 = rotor1; }

    public String getRotor2() { return rotor2; }
    public void setRotor2(String rotor2) { this.rotor2 = rotor2; }

    public String getRotor3() { return rotor3; }
    public void setRotor3(String rotor3) { this.rotor3 = rotor3; }

    public String getStart1() { return start1; }
    public void setStart1(String start1) { this.start1 = start1; }

    public String getStart2() { return start2; }
    public void setStart2(String start2) { this.start2 = start2; }

    public String getStart3() { return start3; }
    public void setStart3(String start3) { this.start3 = start3; }

    public String getNotch1() { return notch1; }
    public void setNotch1(String notch1) { this.notch1 = notch1; }

    public String getNotch2() { return notch2; }
    public void setNotch2(String notch2) { this.notch2 = notch2; }

    public String getNotch3() { return notch3; }
    public void setNotch3(String notch3) { this.notch3 = notch3; }

    public String getReflector() { return reflector; }
    public void setReflector(String reflector) { this.reflector = reflector; }

    public String getPlugboard() { return plugboard; }
    public void setPlugboard(String plugboard) { this.plugboard = plugboard; }

    public String getInputText() { return inputText; }
    public void setInputText(String inputText) { this.inputText = inputText; }

    public String getOutputText() { return outputText; }
    public void setOutputText(String outputText) { this.outputText = outputText; }
}
