package chap09.p14;

public class StaticTest {

	public static void main(String[] args) {
		
		
		// Student 객체를 3개 만든다.
		Student student1 = new Student("길동", 100, 100, 100);
		Student student2 = new Student("순동", 90, 90, 90);
		Student student3 = new Student("무동", 80, 80, 80);
		
		// 정적멤버변수에 공통인 학교이름을 붙인다.
		Student.schooName = "인성고";

		// 출력
		System.out.printf("%s \n", student1);
		System.out.printf("%s \n", student2);
		System.out.printf("%s \n", student3);
		
		//현재 Student의 객체카운트
		System.out.printf("Student의 객체수 %d \n", Student.studentObjectCount);
		
		
	}

}
