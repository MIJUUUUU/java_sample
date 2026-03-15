package exercise11;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;


public class Ex2 {
    public static void main(String[] args) {
        //Person클래스, test 프로그램 작성
        //출력 : Person[나자바:35] 
        
        Set<Person> set = new HashSet<>();
        set.add(new Person("김열공", 20));
        set.add(new Person("최고봉", 56));
        set.add(new Person("우등생", 16));
        set.add(new Person("나자바", 35));

        Iterator<Person> it = set.iterator();

        while(it.hasNext()){ //hasNext -> 다음 데이터 있으면 true
            System.out.println("Person["+ it.next()+"] "); // 다음 데이터 가져오기 
        }
        

    }
}

class Person {
    String name;
    int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,age);
    }

    @Override
    public boolean equals(Object o){
        if (o instanceof Person p ){
            return name.equals(p.name) && age == p.age;
        }
        return false;
    }


    @Override
    public String toString() {
        return name+ ":" + age;
    }
}