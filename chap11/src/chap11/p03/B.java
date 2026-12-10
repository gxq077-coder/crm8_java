package chap11.p03;

public class B extends A {
	
	public final void print1() {
		System.out.println("절대 오버라이딩 하지 말것 print()");
	}
	public void print(int a) {
	System.out.println("fianl오버로드는 아무문제없음.");
	}
	
}
