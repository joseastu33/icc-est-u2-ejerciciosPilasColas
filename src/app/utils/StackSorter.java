package app.utils;
import java.util.ArrayDeque;
import java.util.Stack;
public class StackSorter {

    public void sortStack(Stack<Integer> stack){ //[7, 5, 3, 8] //8 mayor a todos los de ahi, queda en el primero
        ArrayDeque<Integer> pilaDosSortStack = new ArrayDeque<>();
        while(!stack.isEmpty()){
            int elem = stack.pop();
            while(!pilaDosSortStack.isEmpty() && pilaDosSortStack.peek() > elem){ //si es mayor que el sacado (el pop)
                stack.push(pilaDosSortStack.pop());
            }
            pilaDosSortStack.push(elem);
    }
    while(!pilaDosSortStack.isEmpty()){
        stack.push(pilaDosSortStack.pop());
    }
}
}
