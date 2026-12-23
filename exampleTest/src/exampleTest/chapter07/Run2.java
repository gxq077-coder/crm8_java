package exampleTest.chapter07;

import java.util.HashSet;
import java.util.Set;

public class Run2 {

	public static void main(String[] args) {
		
		Set<Student2> set = new HashSet<Student2>();
		set.add(new Student2(1,"홍길동","자바",100));
		set.add(new Student2(2,"홍길동","자바",100));

		
		System.out.println("================학생 정보 출력=================");
		for (Student2 student2 : set) {
			System.out.printf("%s \n",student2);
		}
	    //3.학생 성적 출력
			//학생 점수 합계 : 315 
			//학생 점수 평균 : 63.0
		System.out.println("================학생 성적 출력=================");
		int total = 0;
		for (Student2 student2 : set) {
			total = total + student2.getScore();
		}
		System.out.printf("학생 점수 합계 : %d \n", total);
		System.out.printf("학생 점수 평균 : %d \n", total/2);
		
		
	}

}
