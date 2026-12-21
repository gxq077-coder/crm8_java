package exampleTest.chapter05;

import java.util.HashSet;
import java.util.Set;

public class Example7_test {

	public static void main(String[] args) {
			// 로또번호 자동생성 프로그램을 작성하는데 중복 값 없이 출력하세요.

			// 1. 입력개체 : scanner 추후 데이터베이스

			// 2. 반복문(무한루프- 로또번호 6번 반복해서 배열저장.)

			// 2-1. 랜덤을 통해서 로또번호 범위에 들어올때까지 반복실행 (무한루프)

			int[] lottoArray = new int[6];
			int number = 0;
			for (int i = 0; i < 6; i++) {
				// 랜덤으로 뽑아서 저장, 혹은 사용자로 부터 입력 받음
				// 뽑는번호가 타당한지 체크 (범위, 중복), 안되면 될때까지 점검
				while (true) {
					number = (int) (Math.random() * (45 - 1 + 1) + 1);
					// 배열속에서 중복된 값이 있는지 체크
					boolean findFlag = false;
					for (int j = 0; j < lottoArray.length; j++) {
						if (number == lottoArray[j]) {
							findFlag = true;
							break;
						}
					}
					if (findFlag == false) {
						break;
					}
				}//end of while
				lottoArray[i] = number;
			}//end of for
			//출력
			for (int i = 0; i < lottoArray.length; i++) {
				System.out.printf("%-4d",lottoArray[i]);
			}
			System.out.println("\n 당첨!!");
		}//end of main
}