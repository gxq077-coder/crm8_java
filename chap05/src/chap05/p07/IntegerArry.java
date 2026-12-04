package chap05.p07;

public class IntegerArry {

	public static void main(String[] args) {
		// 배열객체 타입을 선언한다.
		int num = 10;
		int[] intArray = new int[3];
		
		// 0번에는 10, 1번 20, 2번 30 입력
		
		for (int i = 0; i < intArray.length; i++) {
			intArray[i]= 10*(i+1);
			System.out.printf("int[%d] = %d \n", i, intArray[i]);
		}
		
		
//		for (int i = 0; i < intArray.length; i++) {
//			System.out.printf("int[%d] = %d \n", i,intArray[i]);
//			
//		}
//		
//		System.out.printf("int[1] = %d \n", intArray[1]);
//		System.out.printf("int[2] = %d \n", intArray[2]);
		
		// 

	}

}
