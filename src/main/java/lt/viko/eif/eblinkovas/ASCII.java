package lt.viko.eif.eblinkovas;

public class ASCII implements Sifravimas {

    private final int startASCII = 32;
    private final int endASCII = 126;
    private final int intervalasASCII = endASCII - startASCII + 1;

    public String sifruoti(String text, String key) {
        return apdorotas(text, key, true);
    }

    public String issifruoti(String text, String key) {
        return apdorotas(text, key, false);
    }

    private String apdorotas(String text, String key, boolean sifruoti) {
        StringBuilder galutinis = new StringBuilder();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);

            if (currentChar >= startASCII && currentChar <= endASCII) {
                char keyChar = key.charAt(keyIndex % key.length());

                int textValue = currentChar - startASCII;
                int keyValue = keyChar - startASCII;

                int newValue;

                if (sifruoti) {
                    newValue = (textValue + keyValue) % intervalasASCII;
                } else {
                    newValue = (textValue - keyValue + intervalasASCII) % intervalasASCII;
                }
                galutinis.append((char) (newValue + startASCII));
                keyIndex++;

            } else {
                galutinis.append(currentChar);
            }
        }
        return galutinis.toString();
    }
}
