package org.example;
import java.util.LinkedList;
import java.util.Queue;

    public class StackUsingTwoQueues {

        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        // Push operation
        public void push(int x) {
            // Step 1: push to q2
            q2.add(x);

            // Step 2: move all elements from q1 to q2
            while (!q1.isEmpty()) {
                q2.add(q1.remove());
            }

            // Step 3: swap q1 and q2
            Queue<Integer> temp = q1;
            q1 = q2;
            q2 = temp;
        }

        // Pop operation
        public int pop() {
            if (q1.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return q1.remove();
        }

        // Top operation
        public int top() {
            if (q1.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return q1.peek();
        }

        // Check empty
        public boolean isEmpty() {
            return q1.isEmpty();
        }

        public static void main(String[] args) {
            StackUsingTwoQueues stack = new StackUsingTwoQueues();

            stack.push(10);
            stack.push(20);
            stack.push(30);

            System.out.println(stack.pop()); // 30
            System.out.println(stack.top()); // 20
            System.out.println(stack.pop()); // 20
        }
    }

}
