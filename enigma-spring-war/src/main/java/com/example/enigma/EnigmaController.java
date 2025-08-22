package com.example.enigma;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class EnigmaController {

    private static final String REFLECTOR_B = "YRUHQSLDPXNGOKMIEBFZCWVJAT";
    private static final String REFLECTOR_C = "FVPJIAOYEDRZXWGCTKUQSBNMHL";

    @GetMapping
    public String index(Model model) {
        model.addAttribute("req", new EnigmaRequest());
        return "index";
    }

    @PostMapping("/simulate")
    public String simulate(@ModelAttribute("req") EnigmaRequest req, Model model) {
        String refl = "B".equalsIgnoreCase(req.getReflector()) ? REFLECTOR_B : REFLECTOR_C;
        Reflector reflector = new Reflector(refl);

        Rotor r1 = new Rotor(req.getRotor1(), letterToPos(req.getStart1()), firstChar(req.getNotch1()));
        Rotor r2 = new Rotor(req.getRotor2(), letterToPos(req.getStart2()), firstChar(req.getNotch2()));
        Rotor r3 = new Rotor(req.getRotor3(), letterToPos(req.getStart3()), firstChar(req.getNotch3()));

        Plugboard plugboard = new Plugboard(req.getPlugboard());

        EnigmaMachine machine = new EnigmaMachine(r1, r2, r3, reflector, plugboard);
        String result = machine.process(req.getInputText() == null ? "" : req.getInputText());
        req.setOutputText(result);

        model.addAttribute("req", req);
        return "index";
    }

    private int letterToPos(String s) {
        if (s == null || s.isEmpty()) return 0;
        char c = Character.toUpperCase(s.charAt(0));
        if (c < 'A' || c > 'Z') return 0;
        return c - 'A';
    }

    private char firstChar(String s) {
        if (s == null || s.isEmpty()) return 'Z';
        char c = Character.toUpperCase(s.charAt(0));
        if (c < 'A' || c > 'Z') return 'Z';
        return c;
    }
}
