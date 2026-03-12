package ch10;

import java.util.function.Predicate;

public class LambdaDemo3 {

    public static void main(String[] args) {
    MyFunction func = new MyFunction() {
    @Override
    public void myMethod() {
        System.out.println("익명 객체입니다.");
    }
};
    
        aMethod(func);
        MyFunction ff = bMethod();
        ff.myMethod();

        Predicate<String> isEmpty = t-> t.length() == 0; // 문자열이 비어있는지 검사하는 람다식 
        System.out.println(isEmpty.test(""));
        
    }
    static void aMethod(MyFunction f) {
                f.myMethod();

    }
        static MyFunction bMethod() {
            return () -> System.out.println("람다식입니다.");// 익명객체를 반환
        }

    

    public LambdaDemo3() {
    }
}

@FunctionalInterface
interface MyFunction {
    void myMethod();
}

