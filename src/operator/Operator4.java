package operator;

public class Operator4 {

    public static void main(String[] args) {
        int sum3 = 2 * 2 + 3 * 3;
        int sum4 = (2 * 2) + (3 * 3);
        System.out.println("sum3 = " + sum3);
        System.out.println("sum4 = " + sum4);
        // 괄호를 넣어주는 것이 더 명확하고 이해하기 쉽다.
        /*
        괄호가 우선순위가 가장 높고,
        대입 연산자(=)가 가장 낮다.
         */
    }
}
