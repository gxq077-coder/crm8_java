package exampleTest.chapter02;

import java.util.Scanner;

public class example01 {
	//키보드로입력받은하나의정수가양수이면“양수다”, 양수가아니면“양수가아니다＂를출력하세요.

	public static void main(String[] args) {
		
		//1.키보드로부터 입력 받는다.
		Scanner scan = new Scanner(System.in);
		System.out.print("-정수:");
		String data = scan.nextLine();
		
		try {
			
			//2.입력받은 문자열을 정수로 변환.
			int number = Integer.parseInt(data);
			
			//3.0이거나 크면 양수 아니면 음수.
			if (number >= 0) {
				System.out.printf("number : %d => %s \n", number,"양수");
						} else {
				System.out.printf("number : %d => %s \n", number,"음수");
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
