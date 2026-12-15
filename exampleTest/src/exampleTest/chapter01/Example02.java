package exampleTest.chapter01;

import java.util.Scanner;

public class Example02 {
	public static void main(String[] args) {
		// 키보드로두개의정수를입력받아두수의합, 차, 곱, 나누기한몫과나머지를출력하세요.
		//입력데이터예시)		첫번째정수: 23		두번째정수: 7
		
		Scanner scan = new Scanner(System.in);
		
		 // 첫 번째 정수 입력
    System.out.println("첫번째 정수: ");
    String strNum1 = scan.nextLine();
    int num1 = Integer.parseInt(strNum1);

    // 두 번째 정수 입력
    System.out.println("두번째 정수: ");
    String strNum2 = scan.nextLine();
    int num2 = Integer.parseInt(strNum2);

    // 입력값 출력
    System.out.printf("첫번째 정수: %d \n", num1);
    System.out.printf("두번째 정수: %d \n", num2);

    // 계산식 출력
    System.out.printf("더하기 결과 : %d \n", add(num1, num2));
    System.out.printf("빼기 결과 : %d \n", subtract(num1, num2));
    System.out.printf("곱하기 결과 : %d \n", multiply(num1, num2));
    System.out.printf("나누기 몫 결과 : %d \n", divide(num1, num2));
    System.out.printf("나누기 나머지 결과: %d \n", remainder(num1, num2));

}

// 더하기
public static int add(int num1, int num2) {
    return num1 + num2;
}

// 빼기
public static int subtract(int num1, int num2) {
    return num1 - num2;
}

// 곱하기
public static int multiply(int num1, int num2) {
    return num1 * num2;
}

// 나누기
public static int divide(int num1, int num2) {
    return num1 / num2;
}

// 나머지
public static int remainder(int num1, int num2) {
    return num1 % num2;
}
}
