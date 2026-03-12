package ch10;

public class LamdaDemo6 {
    public static void main(String[] args) {
        String s = "hello";
        

        UseThis u = (s1) ->{ //외부지역변수를 람다식 변수로 선언하는것은 안됨.
            s1 = s+",java"; //외부 지역변수를 참조할 수는 있지만 람다식 내부에서  지역변수의 값을 변경할 수는 없다. (final이 붙은 지역변수처럼 사용됨)
            System.out.println(s1 + " useThis 람다식 구현체입니다.");
        };
        u.use("hi ");

    }
    
}
@FunctionalInterface
interface UseThis  {
    void use(String s);

    
}