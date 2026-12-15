package exampleTest.chapter01;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		// 실수형으로국어, 영어, 수학세과목의점수를입력받아총점과평균을출력하세요.
		//이때총점과평균은정수형으로처리하세요
		//입력데이터예시)
		//국어: 90.0--
		//영어: 90.0
		//수학: 90.0
		
		//출력예시
		//국어 : 
		//영어 : 
		//수학 : 
		//총점 :
		//평균 :
		
		Scanner scan = new Scanner(System.in);

		System.out.println("국어점수를 입력하세요: ");
		String strKor = scan.nextLine();
		double kor = Integer.parseInt(strKor);

		System.out.println("영어점수를 입력하세요: ");
		String strEng = scan.nextLine();
		double eng = Integer.parseInt(strEng);
		
		System.out.println("수학점수를 입력하세요: ");
		String strMeth = scan.nextLine();
		double meth = Integer.parseInt(strMeth);
		
		System.out.printf("국어 : %d \n",kor);
		System.out.printf("영어 : %d \n",eng);
		System.out.printf("수학 : %d \n",meth);
		System.out.printf("총점 : %.2f \n",total(kor, eng, meth));
		System.out.printf("평균 : %.2f \n",average());
		
		

	}
	
	public static double total(double kor,double eng,double meth) {
		return kor + eng + meth;
	}
	public static double average() {
		return total(0.0,0.0,0.0) / 3.0;
	}

	
}
