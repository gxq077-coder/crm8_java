package exampleTest.chapter03;

import java.util.Scanner;

public class Example01 {

	
		// 아래예시와같이메뉴를출력하고메뉴번호를누르면“OO 메뉴입니다.”를출력하고,
		//종료번호를누르면“프로그램이종료됩니다.“를출력하세요
		
		public static void main1(String[] args) {
			
			//1.메뉴출력
					
			System.out.println("1. 입력 \n");
			System.out.println("2. 수정 \n");
			System.out.println("3. 조회 \n");
			System.out.println("4. 삭제 \n");
			System.out.println("7. 종료 \n");
			
			//1.키보드로부터 입력 받는다.
			Scanner scan = new Scanner(System.in);
			System.out.print("메뉴번호를 입력하세요.");
			String data = scan.nextLine();
			
			int no = Integer.parseInt(scan.nextLine());
			
			switch (no) {
			case 1:
				System.out.println("1.입력 메뉴입니다.");
				break;
			case 2:
				System.out.println("2.수정 메뉴입니다.");
				break;
			case 3:
				System.out.println("3.삭제 메뉴입니다.");
				break;
			case 4:
				System.out.println("4.조회 메뉴입니다.");
				break;
			case 7:
				System.out.println("7. 프로그램 종료입니다.");
				break;
			default:
				System.out.println("잘못 입력하였습니다.");
				break;
			}
	}

}
