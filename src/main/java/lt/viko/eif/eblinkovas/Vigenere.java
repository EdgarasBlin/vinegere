package lt.viko.eif.eblinkovas;


public class Vigenere {

    public String logika(String text, String key, char[] alphabet, boolean sifruoti) {

        StringBuilder galutinis = new StringBuilder();
        key = key.toUpperCase();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char ivestasChar = text.charAt(i);
            int alphabetIndex = indexOf(alphabet, Character.toUpperCase(ivestasChar));

            if (alphabetIndex != -1) {
                int keyCharIndex = indexOf(alphabet, key.charAt(keyIndex % key.length()));
                int newIndex;

                if (sifruoti) {
                    newIndex = (alphabetIndex + keyCharIndex) % alphabet.length;
                } else {
                    newIndex = (alphabetIndex - keyCharIndex + alphabet.length) % alphabet.length;
                }
                char newChar = alphabet[newIndex];
                if (Character.isLowerCase(ivestasChar)) {
                    newChar = Character.toLowerCase(newChar);
                }
                galutinis.append(newChar);
                keyIndex++;
            } else {
                galutinis.append(ivestasChar);
            }


        }
        return galutinis.toString();
    }

    private int indexOf(char[] array, char c) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == c) return i;
        }
        return -1;
    }
}
