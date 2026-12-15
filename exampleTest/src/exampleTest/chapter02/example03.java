package exampleTest.chapter02;

import java.util.Scanner;

public class example03 {
	//키보드로입력받은하나의정수가짝수이면“짝수다”, 짝수가아니면“홀수다”를출력하세요

	public static void main(String[] args) {
		
		//1.키보드로부터 입력 받는다.
		Scanner scan = new Scanner(System.in);
		System.out.print("정수:");
		String data = scan.nextLine();
		
		try {
			
			//2.입력받은 문자열을 정수로 변환.
			int number = Integer.parseInt(data);
			
			//3.정수가 짝수이면 "짝수다", 짝수가아니면“홀수다”
			if (number % 2 == 0) {
				System.out.printf("number : %d => %s \n", number,"짝수");
			} else {
				System.out.printf("number : %d => %s \n", number,"홀수");
			}
			
		} catch (NumberFormatException e) {
			System.out.println("정수를 다시 입력해주세요!!");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		
		
		//4.종료
		scan.close();
		System.out.println("The end!");
		
		
		
		
		

	}

}
