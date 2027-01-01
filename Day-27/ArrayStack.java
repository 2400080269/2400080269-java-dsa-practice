public class ArrayStack {
    private int[] data = new int[5];
    private int top = -1;

    void push(int value) {
        if (top == data.length - 1) {
            System.out.println("Stack is full");
            return;
        }
        data[++top] = value;
    }

    int pop() {
        if (top == -1) throw new IllegalStateException("Stack is empty");
        return data[top--];
    }

    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());
    }
}
