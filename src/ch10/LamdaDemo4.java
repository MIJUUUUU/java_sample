package ch10;

import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;


public class LamdaDemo4 {
    //runnable, consumer 구현체
    public static void main(String[] args) { 
        Runnable r = () -> System.out.println("runnable 구현체입니다."); // Runnable 인터페이스의 람다식
        r.run();
    

       Consumer<String> c = t ->  System.out.println("Consumer 구현체입니다."); // Consumer 인터페이스의 람다식
        c.accept("hello");

        Supplier <String> s = () ->  "Hello";
        System.out.println(s.get());
    }
}
    class Test<T, R> {
        R apply(T t) {
            return null;
        }
    }
    //    public interface fu
    //     Function<tT, R>
