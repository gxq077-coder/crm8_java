package exampleTest.chapter02;

import java.util.Scanner;

public class example02 {
	

	public static void main(String[] args) {
		
		//1.키보드로부터 입력 받는다.
		Scanner scan = new Scanner(System.in);
		System.out.print("정수:");
		String data = scan.nextLine();
		
		try {
			
			//2.입력받은 문자열을 정수로 변환.
			int number = Integer.parseInt(data);
			
			//3.양수이면 양수, 0이면 0, 0이 아니면 음수.
			if (number > 0) {
				System.out.printf("number : %d => %s \n", number,"양수");
			} else if(number == 0) {
				System.out.printf("number : %d => %s \n", number,"0");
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
