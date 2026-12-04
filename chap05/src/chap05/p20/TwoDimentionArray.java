package chap05.p20;

public class TwoDimentionArray {

	public static void main(String[] args) {
		// 이차원배열 int[][] 2행3열 배열을 선언한다.
		int[][] intArray = new int[][] { { 1, 2, 3 }, { 4, 5, 6 } };

		// intArray 주소값을 출력한다.
		System.out.printf("intArray주소 = %d \n", System.identityHashCode(intArray));
		System.out.printf("intArray[0] = %d \n", System.identityHashCode(intArray[0]));
		System.out.printf("intArray[1] = %d \n", System.identityHashCode(intArray[1]));

		for (int j = 0; j < intArray.length; j++) {
			System.out.printf("**** %d 단 ****\n", j);
			for (int i = 0; i < intArray[j].length; i++) {
				System.out.printf("intArray[%d][%d] = %d \n", j, i, intArray[j][i]);
			}
			
			for (int k = 0; k < 1+1; k++) {
				System.out.printf("**** %d 단 ****\n", k);
			for (int i = 0; i < 2+1; i++) {
				System.out.printf("intArray[%d][%d] = %d \n",k, i, intArray[k][i]);
				}
			}
			System.out.printf("intArray.length = ");
		}
	}


}
