package exampleTest.chapter01;

import java.util.Scanner;

public class Example05 {

	public static void main(String[] args) {
		//키보드로문자하나를입력받아그문자의정수값(유니코드)을출력하세요.
		//입력데이터예시; 문자: A
		//출력예시: 
		//문자 : A
		//A unicode : 65
		//문자 : a
		//A unicode : 97
		
		Scanner scan = new Scanner(System.in);

		System.out.println("영어 대문자를 입력하세요: ");
		String chr = scan.nextLine();		
		
		System.out.printf("문자 : %s \n",chr.toUpperCase()); 
		System.out.printf("%s unicode : %s \n",chr.getBytes(),chr.getBytes()); 
		
		System.out.printf("문자 : %s \n",chr.toLowerCase()); 
		System.out.printf("%s unicode : %s \n",chr.getBytes(),chr.getBytes());
		

	}

}
