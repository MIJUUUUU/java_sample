package ch11;

import java.util.List;
import java.util.Stack;

public class StackDemo {
            public static void main(String[] args) {
                // 스택은 LIFO구조 / 가장 위에(top) 있는 데이터만 접근 가능
                Stack<String> stack = new Stack<>();
                stack.push("A");

                if (! stack.empty()) {
                    System.out.println(stack.peek());
                    System.out.println(stack.pop());

                }

                stack.push("A");
                stack.push("B");
                stack.push("C");
                stack.push("D");

                System.out.println(stack.search("A") + "," +  stack.search("B") + "," + stack.search("C")+ "," + stack.search("D"));


                

            }

    
}
