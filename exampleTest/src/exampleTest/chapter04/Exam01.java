package exampleTest.chapter04;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 사용자로부터한개의값을입력받아그값부터1까지출력하세요.
		//단, 입력한 값은 1보다크거나같아야합니다
		
		Scanner scan = new Scanner(System.in);
		int num = 0;
		
		//무한루프
		for(;true;) {
		//1.사용자로부터 0 이상수를 입력받는다.
			System.out.print("1 이상의 숫자를 입력해주세요:");
			try {
				num = Integer.parseInt(scan.nextLine());							
			} catch (NumberFormatException e) {
				System.out.println("올바른 데이터를 입력해주세요.");
				continue;
			} 
			
			if (num >= 1) {
				break;
			}
			System.out.println("1 이상의 숫자를 입력해주세요!");
		} //end of forpublic static void main(String[] args) {
		
		for (int i = num; i >= 1; i--) {
			System.out.printf("%5d", i);
		}
		
		System.out.println("\n프로그램종료");
	}

}//end of main
