public class StringBuilderPractice {
    public static void main(String[] args) {
        StringBuilder message = new StringBuilder("Hello");
        message.append(" Java");
        message.insert(5, " World");
        message.replace(0, 5, "Welcome");
        System.out.println(message);
    }
}
