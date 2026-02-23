/**
 * Test class to verify the behavior of the GenericStack implementation.
 */
public class StackTest {

    /**
     * Entry point to execute the stack tests.
     *
     */
    public static void main(String[] args) {
        testNumberStack();
        System.out.println();
        testTextStack();
    }

    /**
     * Tests a stack with Integer values.
     * Verifies basic operations, capacity restrictions, and exception handling.
     */
    private static void testNumberStack() {
        System.out.println("Testing Number Stack (Size 3)");
        GenericStack<Integer> stack = new GenericStack<>(3);

        try {
            stack.push(10);
            stack.push(20);
            stack.push(30);
            System.out.println("Pushed: 10, 20, 30");

            System.out.println("List: " + stack.list());
            System.out.println("Peek: " + stack.peek());

            // Attempting to push beyond the defined capacity of 3
            System.out.println("Pushing 40...");
            stack.push(40);
        } catch (StackFullException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Draining the stack completely until the exception breaks the loop
        try {
            while (true) {
                System.out.println("Popped: " + stack.pop());
            }
        } catch (StackEmptyException e) {
            System.out.println("Stack empty.");
        }
    }

    /**
     * Tests a stack with String values.
     * Verifies default capacity initialization and standard LIFO behavior.
     */
    private static void testTextStack() {
        System.out.println("Testing Text Stack");
        GenericStack<String> stack = new GenericStack<>();

        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("List: " + stack.list());

        System.out.println("Popped: " + stack.pop());
        System.out.println("New Top: " + stack.peek());
        System.out.println("Remaining: " + stack.list());
    }
}