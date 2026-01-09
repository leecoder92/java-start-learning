package scanner.ex;

import java.util.Scanner;

public class ScannerWhileEx3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        double average = 0;
        int count = 0;
        System.out.println("숫자를 입력하세요. 입력을 중단하려면 -1을 입력하세요:");
        while (true) {
            int temp = input.nextInt();
            if (temp == -1) {
                break;
            }
            sum += temp;
            count++;
        }
        System.out.println("입력한 숫자들의 합계: " + sum);
        average = (double) sum / count;
        System.out.println("입력한 숫자들의 평균: " + average);
    }
}
