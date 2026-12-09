package chap09.test;

public class StudentTest {

	public static void main(String[] args) {
//		정적멤버변수에 클래스명으로 접근해서 초기값입력
//		Student.schooName = "인성고";
//		Student student = new Student();
//		Student.setSchooName("고등학교");
//		student.setSchooName("미림고등학교");
		
//		System.out.printf("공통의멤버변수 %s \n", student.schooName);
		//객체3개
		Student student1 = new Student("길동",100,100,100);
		Student student2 = new Student("창동",100,100,90);
		Student student3 = new Student("제동",100,90,90);
		
		//정적멤버변수
		
		//3개 객체출력
		System.out.printf("%s \n", student1);
		System.out.printf("%s \n", student2);
		System.out.printf("%s \n", student3);
		System.out.printf("전체객체수 %d \n", Student.count);
		
	}

}
