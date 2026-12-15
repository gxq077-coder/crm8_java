package exampleTest.chapter01;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		//영어문자열값을키보드로입력받아문자에서앞에서세개를출력하세요.
		//입력데이터예시)- 문자열: appl
		//출력예시: 
		//문자열을 입력하세요 :
		//첫 번째 문자 : a
		//두 번째 문자 : p
		//세 번째 문자 : p
		
		Scanner scan = new Scanner(System.in);

		System.out.println("영어문자열을 입력하세요.(5글자 이상) : ");
		String engStr = scan.nextLine();
		
		System.out.printf("첫번째 문자 : %s \n",engStr.substring(0,1)); 
		System.out.printf("두번째 문자 : %s \n",engStr.substring(1,2)); 
		System.out.printf("세번째 문자 : %s \n",engStr.substring(2,3)); 
		

	}

}
