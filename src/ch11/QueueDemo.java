package ch11;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args){
        Queue<String> q = new LinkedList<>();
        System.out.println(q.size());
        System.out.println(q.isEmpty());

        // q.remove();
        // q.element(); // q 맨 앞에 있는값 반환 삭제는 안하고.

        // if(! q.isEmpty()) {
        q.peek();//보여줘
        q.poll(); //꺼내는거

        q.offer("a");
        q.offer("b");
        q.offer("c");

        while(! q.isEmpty()) { //q가 비어있지않으면 
            System.out.println(q.poll()); //값 하나씩 꺼내
        }
        // }

    }
    
}
