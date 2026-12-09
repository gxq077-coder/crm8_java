package chap10.p16;

public class MainTest {

	public static void main(String[] args) {
		// 모든 부모는 모든 자식의 번지를 받는다.
		
		A a = new A();
		A a1 = new B();
		A a2 = new C();
		A b1 = new C();
		 
		//1.자식은 모든 부모의 번지를 받을수없다.
		//C c1 = newB()		
		//C c2 = new A();
		//B b2 = new A();
		
		//2.자식은 모든 부모의 번지를 받을수없는데 다운캐스팅이 가능하면 받을수있다.
		A a4 = new B();
		B b2 = (B)a4;
				
	}

}
