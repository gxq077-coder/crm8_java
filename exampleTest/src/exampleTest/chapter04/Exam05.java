package exampleTest.chapter04;

import java.util.Scanner;

public class Exam05 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int num = 0;

        // 1. 정수 입력 및 입력값 검증
        while (true) {

            System.out.print("정수 입력 : ");

            try {
                num = Integer.parseInt(scan.nextLine());

            } catch (Exception e) {
                System.out.println("숫자패턴이 아닙니다.");
                continue;
            }

            if (num >= 1) {
                break;
            }

            System.out.println("올바른 숫자값을 입력해주세요.");
        }

        // 2. 중첩 for문을 이용한 별표 감소 출력
        for (int i = 0; i < num; i++) {

            for (int j = 0; j < num - i; j++) {
                System.out.printf("%c", '*');
            }

            System.out.println();
        }

        System.out.println("The end");

        scan.close();

    } // end of main

} // end of class