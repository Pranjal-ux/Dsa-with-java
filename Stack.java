import java.util.*;

public class Stack {
    int stack[];
    int top;
    int size;

    // Constructor
    public Stack(int stacksize) {
        stack = new int[stacksize];
        top = -1;
        size = stacksize;
    }

    // Insert
    public void push(int element) {
        if (top >= size - 1) {
            System.out.println("Overflow exist");
            return;
        }
        top++;
        stack[top] = element;
    }

    public boolean isEmpty() {
        return top <= -1;
    }

    public int size() {
        return top += 1;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return Integer.MIN_VALUE;
        }
        return stack[top];
    }

    public int pop() {
        int val = peek();
        if (val != Integer.MIN_VALUE) {
            top--;
        }
        return val;
    }

    public void printstack() {
        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i]);
            if (i != top) {
                System.out.print(",");

            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Input the size of stack");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        Stack obj = new Stack(a);
        System.out.println("isEmpty" + obj.isEmpty());
        obj.push(10);
        obj.printstack();
        obj.push(1);
        obj.printstack();
        obj.push(2);
        obj.printstack();
        obj.push(4);
        obj.printstack();
        obj.push(7);
        obj.pop();
        obj.printstack();
        obj.size();
        obj.printstack();
        System.out.println("peek:" + obj.peek());
        obj.printstack();

        sc.close();
    }

}