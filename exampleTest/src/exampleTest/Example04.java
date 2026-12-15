package exampleTest;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		// 키보드로 두개의 정수와 연산기호를 입력받아 연산기호에 맞춰 연산결과를 출력하세요.
		//(단, 두 개의 정수 모두 양수일때만 작동하며 없는 연산기호를 입력했을 시 “잘못입력하였습니다. 프로그램을종료합니다.” 출력)

		Scanner scan = new Scanner(System.in) ;
		
		
		//1.두개의 정수를 입력받는다.
		System.out.print("피연산자입력1:");
		int num1 = Integer.parseInt(scan.nextLine());
		System.out.print("피연산자입력2:");
		int num2 = Integer.parseInt(scan.nextLine());
		System.out.print("연산자입력(+,-,*,/,%):");
		char operator = scan.nextLine().charAt(0);
		
		//2.두개의 정수가 모두 양수일때는 프로그램 종료한다.
		if (!(num1 > 0 && num2 > 0)) {
			System.out.println("두수가 모두 양수이어야만 계산합니다. 죄송합니다. 종료합니다.");
			return;
		}
			switch (operator) {
			case '+':
				System.out.printf("%d + %d = %d \n", num1, num2, num1 + num2);
				break;
			case '-':
				System.out.printf("%d - %d = %d \n", num1, num2, num1 - num2);
				break;
			case '*':
				System.out.printf("%d * %d = %d \n", num1, num2, num1 * num2);
				break;
			case '/':
				System.out.printf("%d / %d = %d \n", num1, num2, num1 / num2);
				break;
			case '%':
				System.out.printf("%d %% %d = %d \n", num1, num2, num1 % num2);
				break;
			
			default:
				System.out.println("잘못 입력하셨습니다. 프로그램 종료합니다.");
				break;
			}
		}
		
	

}
