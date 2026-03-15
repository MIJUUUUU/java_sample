package ch11;

import java.util.HashMap;
import java.util.Map;

public class MapDemo2 {
        public static void main(String[] args){
            Map<Fruit, Integer> map = new HashMap<>();


        Fruit k1 = new Fruit("사과");
        Fruit k2 = new Fruit("바나나");

        int v1 = 10;
        int v2 = 20;

            map.put(k1,v1);
            map.put(k2,v2);
            map.put(null,3);

            System.out.println(map.size());
            System.out.println(map);

        }
    
}

class Fruit {
    String name;

    //생성자
    public Fruit(String name) {
        this.name = name;
    }

    //관련 메서드(hashcode, equals, toString)
    public int hashCode() { //hashCode()로 위치 찾음
        return name.hashCode();
    }

    @Override
    public boolean equals(Object o ) { //.equals()로 같은 객체인지 확인
        if(o instanceof Fruit)
            return ((Fruit)o).name.equals(name);
            return false;
    }

    

    @Override
    public String toString(){
        return name;

    }


}