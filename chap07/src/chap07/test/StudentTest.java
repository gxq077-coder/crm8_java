package chap07.test;

public class StudentTest {

	public static void main(String[] args) {
  Student student = new Student();
		
		student.setName("홍길동");
		student.setBan(1);
		student.setId("1");
		student.setGender("남");
		student.setKor(90);
		student.setEng(85);
		student.setMath(95);
		
//		System.out.println("이름: " + student.getName());
//		System.out.println("반: " + student.getBan() + "반");
//		System.out.println("학번: " + student.getId());
//		System.out.println("성별: " + student.getGender());
//		System.out.println("국어: " + student.getKor() + "점 / 영어: "
//				+ student.getEng() + "점 / 수학: " + student.getMath() + "점");
//		System.out.println("총점: " + student.total() + "점");
//		System.out.println("평균: " + student.average());
//		System.out.println("평점: " + student.grade());
//
//		System.out.println("--------------------");
		
		System.out.printf("%s", student.toString());
		
		
	}



	

}
