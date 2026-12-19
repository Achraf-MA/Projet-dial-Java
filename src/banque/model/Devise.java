package banque.model;

public class Devise {

    private final String code;
    private final String symbole;

    public Devise(String code, String symbole) {
        this.code = code;
        this.symbole = symbole;
    }

    public String getCode() {
        return code;
    }

    public String getSymbole() {
        return symbole;
    }

    @Override
    public String toString() {
        return code + " (" + symbole + ")";
    }
}
