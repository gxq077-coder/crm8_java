package exampleTest.chapter02;

import java.util.Scanner;
import java.util.regex.Pattern;

public class example08 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		//1.주민번호 패턴매칭
		String pattern = "^[0-9]{6}-[1-4]{1}[0-9]{6}$"; 
		
		try {
			//1.주민번호입력(주민번호패턴검색)
			System.out.print("주민번호입력:");
			String registNumber = scan.nextLine();
			boolean flag = Pattern.matches(pattern, registNumber);
			if (flag == false) {
				throw new ResistPatternException("주민번호예외발생");
				//System.out.println("주민번호를 잘못입력하셨습니다. 프로그램종료");
				//return; 
			}
			//2.남자인지 여자인지 구별
			char gender = registNumber.charAt(7);
			switch (gender) {
			case '1':
			case '3':
				System.out.println("남자");
				break;
			case '2':
			case '4':
				System.out.println("여자");
				break;
			default:
				System.out.println("잘못입력으로 성별구별이 안됨!");
				break;
			}
		} catch (ResistPatternException e) {
			System.out.println("주민번호 패턴예외발생");
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("예외발생");
			e.printStackTrace();
		}
		
		
		System.out.println("The end!");

	}

}