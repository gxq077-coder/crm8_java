package exampleTest.chapter01;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {

		// 키보드로 가로, 세로값을 실수형으로 입력받아
		// 사각형의 면적과 둘레를 계산하여 출력하세요.

		// 면적 = 가로 * 세로
		// 둘레 = (가로 + 세로) * 2

		Scanner scan = new Scanner(System.in);

		// 가로길이 입력
		System.out.println("가로길이를 입력하세요: ");
		String strWidth = scan.nextLine();
		double width = Double.parseDouble(strWidth);

		// 세로길이 입력
		System.out.println("세로길이를 입력하세요: ");
		String strHeight = scan.nextLine();
		double height = Double.parseDouble(strHeight);

		// 전체 출력
		System.out.printf("가로 : %.2f \n ", width);
		System.out.printf("세로 : %.2f \n ", height);
		System.out.printf("면적 : %.2f \n ", area(width, height));
		System.out.printf("둘레 : %.2f \n ", perimeter(width, height));

	}

	// 면적계산
	public static double area(double width, double height) {
		return width * height;
	}

	// 둘레계산Perimeter
	public static double perimeter(double width, double height) {
		return (width * height) * 2;
	}

}
