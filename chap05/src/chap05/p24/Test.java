package chap05.p24;

public class Test {

	public static void main(String[] args) {
		//
		int[][] ai = new int[][] { { 1, 2 }, { 3, 4, 5, 6 }, { 7, 8, 9 } };
		for (int j = 0; j < ai.length; j++) {
			System.out.printf("****%d행****\n", j);
			for (int i = 0; i < ai[j].length; i++) {
				System.out.printf("ai[%d][%d] = %d \n", j, i, ai[j][i]);
			}
		}

	}

}
