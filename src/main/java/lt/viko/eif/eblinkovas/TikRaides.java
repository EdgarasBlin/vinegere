package lt.viko.eif.eblinkovas;

public class TikRaides implements Sifravimas {

    private static final char[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private final Vigenere vinegere = new Vigenere();

    @Override
    public String sifruoti(String text, String key) {
        return vinegere.logika(text, key, alphabet, true);
    }

    @Override
    public String issifruoti(String text, String key) {
        return vinegere.logika(text, key, alphabet, false);
    }

}
