
public class GenericStack<T> {

    private Object[] elements; // We use Object[] because Java does not allow creating generic arrays (new T[]).
    private int top;      // Index of the top element
    private int capacity; // Max size of the stack


    public GenericStack() {
        this(10);
    }

    /**
     * Constructor to set a specific size.
     * @param capacity Max number of elements.
     */
    public GenericStack(int capacity) {
        this.capacity = capacity;
        this.elements = new Object[capacity];
        this.top = -1;
    }

    /**
     * Adds an element to the top.
     * @param element The item to add.
     */
    public void push(T element) {
        if (top == capacity - 1) {
            throw new StackFullException("Stack is full. Cannot push element: " + element);
        }
        elements[++top] = element;
    }

    /**
     * Removes and returns the top element.
     * @return The element from the top.
     */
    public T pop() {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty. Cannot pop element.");
        }
        // Cast the Object back to T. Safe because we only put T in via push.
        return (T) elements[top--];
    }

    public T peek() {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty. Cannot peek.");
        }
        return (T) elements[top];
    }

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