public class StackTest {

    public static void main(String[] args) {
        testNumberStack();
        System.out.println();
        testTextStack();
    }

    private static void testNumberStack() {
        System.out.println("Testing Number Stack (Size 3)");
        GenericStack<Integer> stack = new GenericStack<>(3);

        try {
            stack.push(10);
            stack.push(20);
            stack.push(30);
            System.out.println("Pushed: 10, 20, 30");

            // List and Peek
            System.out.println("List: " + stack.list());
            System.out.println("Peek: " + stack.peek());

            // Force overflow
            System.out.println("Pushing 40...");
            stack.push(40);
        } catch (StackFullException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Empty stack
        try {
            while (true) {
                System.out.println("Popped: " + stack.pop());
            }
        } catch (StackEmptyException e) {
            System.out.println("Stack empty.");
        }
    }

    private static void testTextStack() {
        System.out.println("Testing Text Stack");
        GenericStack<String> stack = new GenericStack<>();

        // Push elements
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("List: " + stack.list());

        // Pop and check
        System.out.println("Popped: " + stack.pop());
        System.out.println("New Top: " + stack.peek());
        System.out.println("Remaining: " + stack.list());
    }
}