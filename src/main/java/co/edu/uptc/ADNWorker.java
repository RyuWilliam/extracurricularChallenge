package co.edu.uptc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ADNWorker {

    public ADNChain generateChain(int length) {
        if (length < 4) {
            throw new IllegalArgumentException("La cadena debe tener al menos 4 nucleótidos para incluir todos.");
        }

        List<Character> chainList = new ArrayList<>();

        for (Nucleotid n : Nucleotid.values()) {
            chainList.add(n.getSymbol());
        }
        for (int i = 4; i < length; i++) {
            chainList.add(Nucleotid.random().getSymbol());
        }

        Collections.shuffle(chainList);

        StringBuilder chain = new StringBuilder();
        for (char c : chainList) {
            chain.append(c);
        }

        return new ADNChain(chain.toString());
    }

    public int countNucleotid(char nucleotidSymbol, ADNChain chain) {
        int count = 0;
        for (char s : chain.getChain().toCharArray()) {
            if (nucleotidSymbol == s) {
                count++;
            }
        }
        return count;
    }

    public void switchNucleotids(char nucleotidToChange, char nucleotidSymbol, ADNChain chain) {
        String resultChain = chain.getChain();
        for (char n : chain.getChain().toCharArray()) {
            if (n == nucleotidToChange) {
                resultChain = resultChain.replace(nucleotidToChange, nucleotidSymbol);

            }
            chain.setChain(resultChain);
        }
    }

    public void invert(ADNChain chain) {
        String resultChain = "";
        for (int i = chain.getChain().length() - 1; i >= 0; i--) {
            resultChain += chain.getChain().charAt(i);
        }
        chain.setChain(resultChain);
    }

    public ADNChain complement(ADNChain chain) {
        StringBuilder complementChain = new StringBuilder();

        for (char n : chain.getChain().toCharArray()) {
            switch (n) {
                case 'C':
                    complementChain.append('G');
                    break;
                case 'G':
                    complementChain.append('C');
                    break;
                case 'T':
                    complementChain.append('A');
                    break;
                case 'A':
                    complementChain.append('T');
                    break;
                default:
                    throw new IllegalArgumentException("Símbolo no válido en cadena: " + n);
            }
        }

        return new ADNChain(complementChain.toString());
    }

}
