package exampleTest.chapter01;

import java.util.Scanner;

public class Example03_01 {

	public static void main(String[] args) {

		// 키보드로 가로, 세로값을 실수형으로 입력받아
		// 사각형의 면적과 둘레를 계산하여 출력하세요.

		// 면적 = 가로 * 세로
		// 둘레 = (가로 + 세로) * 2

		Scanner scan = new Scanner(System.in);
		System.out.print("가로:");
		double width = Double.parseDouble(scan.nextLine());
		System.out.print("세로:");
		double height = Double.parseDouble(scan.nextLine());
		
		Rectangle rectangle = new Rectangle(width, height);
		System.out.println(rectangle.toString());
		
		

		// 가로길이 입력
		

		// 세로길이 입력
		

		// 전체 출력
		
	

	// 면적계산
	

	// 둘레계산Perimeter
	
	}
}
