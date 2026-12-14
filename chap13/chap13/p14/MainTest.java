package chap13.p14;

public class MainTest {

	public static void main(String[] args) {
		
		C c = new C() {
			
			@Override
			public void bcd() {
				System.out.printf("오버라이딩된 bcd() \n");	
				cde();
			}
			public void cde() {
				System.out.printf("B객체의 멤버함수 cde() \n");
			}			
		};
		
		c.bcd();

		
//		B b = new B();
//		b.bcd();
//		b.cde();
		
		
		
//		A1 a1 = new A1();
//		a1.abc();
//		
//		A2 a2 = new A2();
//		a2.abc();
		
		
		
	//		// 부 = 자 객체진행(익명이너클래스로 구현한다)
	//		C c = new C() {
	//			
	//			@Override
	//			public void bcd() {
	//				System.out.printf("오버라이딩된 익명자식의 bcd()");
	//				
	//			}
	//		};
	//		//부모객체참조변수 자신의 메소드로 부르면, 자식의 오버라이딩된 함수가 작동된다.
	//		c.bcd();

	}

}
