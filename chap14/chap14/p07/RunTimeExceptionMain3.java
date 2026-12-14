package chap14.p07;

import java.util.Arrays;

public class RunTimeExceptionMain3 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할때는 에러가 발생하지 않음.
		// 실행할때 예외가 발생.
		
		int[] array = new int[] {1,2,3};
		try {			
			for (int i = 0; i < array.length+1; i++) {
				System.out.printf("array[%d] = %d \n",i,array[i]);
			}
			
			System.out.println("배열출력 완료");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("배열길이 예외발생");
			System.out.println(Arrays.toString(array));
		}	catch (Exception e) {
			System.out.println("예외발생");
		
	}
							
		System.out.println("The end!");
	}

}
