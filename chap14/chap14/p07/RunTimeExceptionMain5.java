package chap14.p07;

import java.util.Arrays;

public class RunTimeExceptionMain5 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할때는 에러가 발생하지 않음.
		// 실행할때 예외가 발생.

//		String str = "abcdefg";
		String str = null;
		try {
			System.out.printf("str 두번째위치값 = %c \n", str.charAt(1));
			
		} catch (NullPointerException e) {
			System.out.println("위치값 출력 예외발생");
		} catch (Exception e) {
			System.out.println("위예외발생");
		}

		System.out.println("The end!");
	}

}
