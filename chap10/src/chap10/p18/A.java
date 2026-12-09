package chap10.p18;

public class A {
	//멤버변수(인스턴스멤버변수, 정적멤버변수)
	
	private int m ;
	
	
	//생성자(디생,매생,this로 통합, 부모생성자책임)
	
	public A() {
		this(0);
	}


	public A(int m) {
		super();
		this.m = m;
	}
		
	//멤버함수(인스턴스멤버함수,정적멤버함수,오버로딩, 연산기능, 출력기능, get, set)
	
	public int getM() {
		return m;
	}
	
	
	public void setM(int m) {
		this.m = m;
	}
	
	public void abc() {
		System.out.println("A클래스에 있는 abc() 함수입니다.");
	}


	@Override
	public String toString() {
		return "A [m=" + m + "]";
	}
	
	
	
}
