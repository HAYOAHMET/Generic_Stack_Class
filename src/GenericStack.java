/**
 * A generic LIFO stack implementation.
 *
 * @param <T> The type of elements held in this stack.
 */
public class GenericStack<T> {

    private Object[] elements; // Using Object[] because Java prohibits generic array creation (new T[])
    private int top;
    private int capacity;

    /**
     * Creates a stack with a default capacity of 10.
     */
    public GenericStack() {
        this(10);
    }

    /**
     * Creates a stack with the specified capacity.
     *
     * @param capacity The maximum number of elements this stack can hold.
     */
    public GenericStack(int capacity) {
        this.capacity = capacity;
        this.elements = new Object[capacity];
        this.top = -1;
    }

    /**
     * Pushes an element onto the top of this stack.
     *
     * @param element The element to be pushed.
     */
    public void push(T element) {
        if (top == capacity - 1) {
            throw new StackFullException("Stack is full. Cannot push element: " + element);
        }
        elements[++top] = element;
    }

    /**
     * Removes the object at the top of this stack and returns it.
     *
     * @return The element at the top of this stack.
     */
    public T pop() {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty. Cannot pop element.");
        }
        // Safe cast: elements array is only populated with type T via push()
        return (T) elements[top--];
    }

    /**
     * Looks at the object at the top of this stack without removing it.
     *
     * @return The element at the top of this stack.
     */
    public T peek() {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty. Cannot peek.");
        }
        return (T) elements[top];
    }

    /**
     * Returns a string representation of the stack elements, separated by semicolons.
     *
     * @return A semicolon-separated string of elements from bottom to top.
     */
    public String list() {
        if (top == -1) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= top; i++) {
            sb.append(elements[i]);
            if (i < top) {
                sb.append(";");
            }
        }
        return sb.toString();
    }
}