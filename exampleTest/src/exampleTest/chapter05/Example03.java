package exampleTest.chapter05;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		//사용자에게입력받은양의정수만큼배열크기를할당하고
		//1부터 입력받은값까지배열에초기화한후출력하세요.
			
		Scanner scan = new Scanner(System.in);
		
		System.out.print("양의 정수를 입력하세요 : ");
		String data = scan.nextLine();
		int no = Integer.parseInt(scan.nextLine()); 
		
		
		
	
		System.out.println("\n the end");
		
	}
	

}
