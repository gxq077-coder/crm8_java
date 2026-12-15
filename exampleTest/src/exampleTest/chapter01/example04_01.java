package exampleTest.chapter01;

import java.util.Scanner;

public class example04_01 {

	public static void main(String[] args) {
		// 영어문자열값을키보드로입력받아문자에서앞에서세개를출력하세요.
		// 입력데이터예시)- 문자열: apple
		// 출력예시:
		// 문자열을 입력하세요 :
		// 첫 번째 문자 : a
		// 두 번째 문자 : p
		// 세 번째 문자 : p
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("- 문자열 :");
		String strData = scan.nextLine();
		
		System.out.printf("첫번째 문자: %c \n", strData.charAt(0));
		System.out.printf("두번째 문자: %c \n", strData.charAt(1));
		System.out.printf("세번째 문자: %c \n", strData.charAt(2));
		
		for (int i = 0; i < strData.length(); i++) {
			if(i>= 3) {
				break;
			}
			System.out.printf("%d번째문자: %c \n", i+1,strData.charAt(i));
		}
		

	}

}
