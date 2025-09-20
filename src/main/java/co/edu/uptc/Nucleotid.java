package co.edu.uptc;

import java.util.Random;

public enum Nucleotid {
    ADENINE("Adenina", 'A'),
    CYTOSINE("Citosina", 'C'),
    GUANINE("Guanina", 'G'),
    THYMINE("Timina", 'T');

    private final String name;
    private final char symbol;

    Nucleotid(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return symbol;
    }

    private static final Random RANDOM = new Random();

    public static Nucleotid random() {
        Nucleotid[] values = values();
        return values[RANDOM.nextInt(values.length)];
    }
}
