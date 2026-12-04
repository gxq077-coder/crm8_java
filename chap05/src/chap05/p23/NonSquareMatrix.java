package chap05.p23;

public class NonSquareMatrix {

	public static void main(String[] args) {
		// 비정방행렬: 정방행렬[2][3] [0][3], 비정방행렬; [0][2] [1][3]
		int[][] ia = new int[][] { { 1, 2 }, { 3, 4, 5 } };

//		}

		for (int j = 0; j < 1+1; j++) {
			System.out.printf("**** %d ****\n", j);
			for (int i = 0; i < ia[j].length; i++) {
				System.out.printf("ia[%d][%d] = %d \n", j, i, ia[j][i]);
			}
		}

		// 0행 1행 0~2
	}

}
