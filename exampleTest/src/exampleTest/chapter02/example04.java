package exampleTest.chapter02;

import java.util.Scanner;

public class example04 {
	private static Object perNum;

	//모든사람이사탕을골고루나눠가지려고한다. 인원수와사탕개수를키보드로입력받고
	//1인당동일하게나눠가진사탕개수와나눠주고남은사탕의개수를출력하세요.
	
	//입력데이터예시)- 인원수: 29- 사탕개수: 100

	public static void main(String[] args) {
		
		//1.키보드로부터 입력 받는다.
		Scanner scan = new Scanner(System.in);
		System.out.print("인원수:");
		String pNum = scan.nextLine();
		System.out.print("사탕 개수:");
		String cNum = scan.nextLine();
		
		
			
			//2.입력받은 문자열을 정수로 변환.
			int number1 = Integer.parseInt(pNum);
			int number2 = Integer.parseInt(cNum);
			
			
			//3.정수가 짝수이면 "짝수다", 짝수가아니면“홀수다”
			
				System.out.printf("인원 수 : %d \n", number1);
				System.out.printf("사탕 개수 : %d \n", number2);
				System.out.printf("1인당 사탕 개수 : %d \n", perNum(number1, number2));
				System.out.printf("남은 사탕 개수 : %d \n", restNum(number1, number2));
				
		
		//4.종료
		scan.close();
		System.out.println("The end!");

	}
	
	public static int perNum(int number1, int number2) {
	    return number2 / number1;
	}

	public static int restNum(int number1, int number2) {
	    return number2 % number1;
	}
	
	


}
