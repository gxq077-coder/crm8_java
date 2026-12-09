package chap10.p18;

public class B extends A {

//멤버변수(인스턴스멤버변수, 정적멤버변수)
	
	private int n =4;
	
//생성자(디생,매생,this로 통합, 부모생성자책임)
	
	public B() {
		this(0,0);
	}

	public B(int n,int m) {
		super(m);
		this.n = n;
	}

	
//멤버함수(인스턴스멤버함수,정적멤버함수,오버로딩, 연산기능, 출력기능, get, set)
	public int getN() {
		return n;
	}

	public void setN(int n) {
		this.n = n;
	}	
	
	public void bcd() {
		System.out.println("B클래스에 있는 bcd() 함수입니다.");
	}

	@Override
	public String toString() {
		String strData = String.format("m = %d ", this.getM());
		return "B [n=" + n +"," + strData + "]";
	}
		
	
	
}
