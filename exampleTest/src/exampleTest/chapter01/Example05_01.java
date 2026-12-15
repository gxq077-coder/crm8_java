package exampleTest.chapter01;

import java.util.Scanner;

public class Example05_01 {

	public static void main(String[] args) {
			//키보드로문자하나를입력받아그문자의정수값(유니코드)을출력하세요.
			//입력데이터예시; 문자: A
			//출력예시: 
			//문자 : A
			//A unicode : 65
			//문자 : a
			//A unicode : 97
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("문자한개입력: ");
		String strData = scan.nextLine();
		char charData = strData.charAt(0);
		
		System.out.printf("첫번째문자 : %c \n", charData);
		System.out.printf("%c 유니코드 : %d \n",charData, (int)charData);
				
				

	}

}
