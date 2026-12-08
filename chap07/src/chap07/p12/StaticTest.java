package chap07.p12;

public class StaticTest {

	public static void main(String[] args) {
		//정적멤버함수는 정적멤버변수와 정적함수만 사용할수있다.
		int[] array = new int[] {10,20,30};
		printArray(new int[] {11,21,31});

	}
	
	//정수형 배열객체를 받ㄷ는 정적 멤버함수
	public static void printArray(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.printf("array[%d] = %d \n", i,array[i]);
		}

	}
}
