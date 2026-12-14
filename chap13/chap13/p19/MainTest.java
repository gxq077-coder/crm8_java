package chap13.p19;

public class MainTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C c = new C();
		c.bcd();
		
		A.B b = new C();
		b.bcd();
		
		A.B b2 = new A.B() {			
			@Override
			public void bcd() {
				System.out.printf("익명 오버라이딩 bcd함수 \n");				
			}
		};
		b2.bcd();
	}

}
