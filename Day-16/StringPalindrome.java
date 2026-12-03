public class StringPalindrome {
    public static void main(String[] args) {
        String text = "level";
        int left = 0;
        int right = text.length() - 1;
        boolean palindrome = true;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not palindrome");
    }
}
