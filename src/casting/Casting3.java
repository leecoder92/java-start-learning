package casting;

public class Casting3 {
    public static void main(String[] args) {
        long maxIntValue = 2147483647; // int 최고값
        long maxIntOver = 2147483648L; // int 최고값 + 1(초과)
        int intValue = 0;

        intValue = (int) maxIntValue; // 형변환
        System.out.println("maxIntValue Casting = " + intValue);

        intValue = (int) maxIntOver; // 형변환
        System.out.println("maxIntOver Casting = " + intValue); // 오버플로우되어서 가장 작은 수부터 시작함
    }
}
