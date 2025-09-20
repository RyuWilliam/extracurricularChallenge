package co.edu.uptc;

/**
 * Representa una cadena de ADN.
 */
public class ADNChain {
    private String chain;

    public ADNChain(String chain) {
        this.chain = chain;
    }

    public String getChain() {
        return chain;
    }

    public void setChain(String chain) {
        this.chain = chain;
    }

    @Override
    public String toString() {
        return chain;
    }
}
