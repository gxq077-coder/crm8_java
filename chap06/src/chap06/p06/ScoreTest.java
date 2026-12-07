package chap06.p06;

public class ScoreTest {

	public static void main(String[] args) {
		// 학생의 성적정보를 입력받고, 총점, 평균, 전체내용을 출력한다.
		// 홍길동, 3반, 10번, 남자, 국어100, 수학100, 과학90
		// 객체만든다.
		Score score = new Score();
		
		// 멤버변수에 값을 등록한다.
		score.setName("홍길동");
		score.setBan(3);
		score.setNo(10);
		score.setGender(false);
		score.setMath(100);
		score.setKor(100);
		score.setSci(90);
		
		//총점을 출력한다.
		System.out.printf("총점 = %5d \n", score.total());
		
	  //평균을 출력한다.
			System.out.printf("총점 = %.2f \n", score.average());
		
		//전체내용을 출력한다.
			System.out.printf("%s \n", score.toString());
			System.out.printf("%s \n", score.total());
		
		
		
	}

}
