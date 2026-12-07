package chap07.p03;

public class A {
	
	//멤버변수
	
	int m;
	int n;
		
	//멤버함수(getter,setter)
	
	public int getM() {
		return m;
	}
	public void setM(int m) {
		this.m = m;
	}
	public int getN() {
		return n;
	}
	public void setN(int n) {
		this.n = n;
	}
		
	//멤버함수(출력함수:toString)
		@Override
	public String toString() {
		return "A [m=" + m + ", n=" + n + "]";
	}
		
	//멤버함수(계산함수: m값으르 이용해서 구구단을 출력)
			
	public void work1() {
		//this.m단 출력(1~9)
		for (int i = 1; i < 10; i++) {
			System.out.printf(" %d * %d = %d \n", this.m, i, this.m*1 );
		}
		
		//멤버함수(계산함수: m*n + value 출력하는 기능)		
		
	public void work2(int value) {
			System.out.printf(" %d * %d + %d = %d \n", m, n, value, m *n + value);
		}
	}
		
	
}
