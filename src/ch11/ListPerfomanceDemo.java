package ch11;

import java.util.ArrayList;
import java.util.LinkedList;

public class ListPerfomanceDemo {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>(); //캐패스트리 10개 기본
        LinkedList<Integer> ll = new LinkedList<>(); //0

        //ArrayList에 10만건 데이터 추가/ 1)맨뒤에 항목 추가 2)맨앞에 항목 추가
        long start = System.nanoTime(); //현재시간재기
        for (int i = 0; i < 100000; i++) {
            // al.add(i);
            al.add(0, i);
        }
        
            //삭제해보기    
        long start2 = System.nanoTime(); //현재시간재기
        for (int i = 0; i < 100000; i++) {
            al.remove(0);
        }


        long end = System.nanoTime();
        System.out.println("ArrayList로 처리한 시간 : " + (end - start2));

        //LinkedList에 10만건 데이터 추가
        start = System.nanoTime(); //현재시간재기

        for (int i = 0; i < 100000; i++) {
            // ll.add(i);
            ll.addFirst(i);

        }
          //삭제해보기    
        start2 = System.nanoTime(); //현재시간재기
        for (int i = 0; i < 100000; i++) {
            ll.removeFirst();
        }
        end = System.nanoTime();
        System.out.println("LinkedList로 처리한 시간 : " + (end - start2));
        

    }
    
}
