package chapter07.p26;

public class ThisTest {

	public static void main(String[] args) {
		// Student 객체를 만들어서 출력해보는 기능 구현
		Student student = new Student();
		Student student2 = new Student("저길동",2,10);
		Student student3 = new Student("구길동",3,20,"광주일고",false);
		Student student4 = new Student("마길동",4,30,"광주일고",true);
		
		
		
		//출력
		System.out.println(student);
		System.out.println(student2.toString());
		System.out.println(student3.toString());
		System.out.println(student4.toString());

	}

}
