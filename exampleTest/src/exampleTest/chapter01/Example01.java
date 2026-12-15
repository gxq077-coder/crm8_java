package exampleTest.chapter01;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		// 이름, 성별, 나이, 키를 입력받아 각각의 값을 변수에 담고 출력하세요.
		// 힌트) 문자열에서 특정문자를 추출하고자 할 경우: charAt(위치) 활용!

		// 입력데이터예시)- 이름: 아무개- 성별: 남- 나이: 20- 키: 180.

		// 키보드에서 값을 입력 받는 기능

		Scanner scan = new Scanner(System.in);

		System.out.println("이름을 입력하세요: ");
		String name = scan.nextLine();

		System.out.println("성별을 입력하세요(남/여): ");
		String gender = scan.nextLine();
		
		System.out.println("나이를 입력하세요: ");
		String strAge = scan.nextLine();
		int age = Integer.parseInt(strAge);
		
		System.out.println("키를 입력하세요(Cm): ");
		String strHeight = scan.nextLine();
		double height = Double.parseDouble(strHeight);
		
		System.out.printf("-이름: %s \n",name);
		System.out.printf("-성별: %s \n",gender);
		System.out.printf("-나이: %s \n",age);
		System.out.printf("-키: %s \n",height);

	}

}
