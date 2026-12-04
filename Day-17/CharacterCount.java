public class CharacterCount {
    public static void main(String[] args) {
        String text = "Hello Java";
        int vowels = 0;
        int letters = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (Character.isLetter(ch)) {
                letters++;
                if ("aeiou".indexOf(ch) >= 0) vowels++;
            }
        }

        System.out.println("Letters: " + letters);
        System.out.println("Vowels: " + vowels);
    }
}
