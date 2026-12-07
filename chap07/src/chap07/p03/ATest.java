package chap07.p03;

public class ATest {

	public static void main(String[] args) {
		// A객체 생성
		A a = new A();
		
		// 멤버변수 m = 3, n = 4 저장한다.
		//a.setM(3);
		//a.setN(4);
		
		// 멤버변수 m, n을 출력한다.
		System.out.printf("a.m = %d \n", a.getM());
		System.out.printf("a.n = %d \n", a.getN());
		
		//멤버함수를 work1(), work2() 를 불러서 사용한다..
		a.work1();
		a.work2(10);
		

	}

}
