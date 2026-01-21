import java.util.Stack;

public class Stacks {
    static void main(String[] args) {
        // stack = LIFO data structure. Last-In First-Out
        //          store objects into a sort of "vertical tower"
        //          push() to add to the top
        //          pop() to remove from the top
        Stack<String> stack = new Stack<String>();

        stack.push("1");
        stack.push("2");
        stack.push("3");
        stack.push("4");
        stack.push("5");
        stack.push("6");

        String my = stack.peek();

        System.out.println(my);
        System.out.println(stack);

        // uses of stacks?
        // 1. undo/redo feature in text editors
        // 2. moving back/forward through browser history
        // 3. backtracking algorithms (maze, file directories)
        // 4. calling functions (call stack)
    }
}
