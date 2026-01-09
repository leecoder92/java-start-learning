package operator;

public class Operator1 {

    public static void main(String[] args) {
        int a = 5;
        int b = 2;

        // 덧셈
        int sum = a + b;
        System.out.println("a + b = " + sum);

        // 뺄셈
        int diff = a - b;
        System.out.println("a - b = " + diff);

        // 곱셈
        int multi = a * b;
        System.out.println("a * b = " + multi);

        // 나눗셈
        int div = a / b;
        System.out.println("a / b = " + div); // 소수점 표현 안됨(버림)

        // 나머지
        int mod = a % b;
        System.out.println("a % b = " + mod);

        // 0으로 나누는 것은 수학적으로 허용되지 않음
        // int z = 10 / 0;
    }
}
