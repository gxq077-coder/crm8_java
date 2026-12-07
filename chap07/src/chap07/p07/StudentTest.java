package chap07.p07;

public class StudentTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student student = new Student();
		
		student.setName("아테네");
		student.setBan(1);
		student.setNum(7);
		student.setGender(true);
		student.setKor(95.5);
		student.setEng(100);
		student.setMath(87.5);
		
		System.out.printf("총점 = %.2f \n", student.total());
		
		System.out.printf("평균 = %.2f \n", student.average());
		
		System.out.printf("%s \n", student);

	}


	
}
