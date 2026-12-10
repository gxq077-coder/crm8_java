package chap11.p03;

public class A {
	
  //멤변(인멤,정멤,상수)
	int a;
	final double PI = 3.141592;
	static final double PI2 = 3.1415923478;
	
  //생성자(디생,매생,this통합,부모생성자책임)
	
	public A() {
		this(0);
	}

	public A(int a) {
		super();
		final int TK = 10;
		this.a = a;
		
	}
	
	
	
  //멤함(인멤함,정멤함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public void print1() {
		System.out.println("절대 오버라이딩 하지 말것 print()");
	}
	
	public void print() {
	System.out.println("fianl오버로드는 아무문제없음.");
	}
	
	
	

}
