package exampleTest.chapter02;

import java.util.Scanner;

public class example07_01 {

    public static void main(String[] args) {

        // 1. 키보드로부터 입력받는다.
        Scanner scan = new Scanner(System.in);

        System.out.print("- 국어:");
        String strKor = scan.nextLine();

        System.out.print("- 영어:");
        String strEng = scan.nextLine();

        System.out.print("- 수학:");
        String strMath = scan.nextLine();

        // 2. 입력받은 문자열을 숫자로 변환
        int kor = Integer.parseInt(strKor);
        int eng = Integer.parseInt(strEng);
        int math = Integer.parseInt(strMath);

        // 3. 총점
        int total = kor + eng + math;

        // 4. 평균
        double average = total / 3.0;

        // 5. 합격 여부
        String pass;

        if (kor >= 40 && eng >= 40 &&
            math >= 40 && average >= 60) {

            pass = "합격";

        } else {
            pass = "불합격";
        }

        // 6. 출력
        System.out.printf("국어 : %d \n", kor);
        System.out.printf("영어 : %d \n", eng);
        System.out.printf("수학 : %d \n", math);
        System.out.printf("합계 : %d \n", total);
        System.out.printf("평균 : %.2f \n", average);
        System.out.printf("결과 : %s \n", pass);

        // 7. 종료
        scan.close();
        System.out.println("The end!");
    }
}