package chap11.p03;

public class FinalTest {

	public static void main(String[] args) {
		// A라는 객체를 생성하고, 상수멤버변수를 수정해본다.
		
		A aobj = new A(10);
		aobj.a = 10;
		//obj.PI = 3.14159245;
		System.out.println(aobj.PI);
		
	}

}
