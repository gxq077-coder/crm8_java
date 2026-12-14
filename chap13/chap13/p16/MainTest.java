package chap13.p16;

public class MainTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C c = new C();
//		A a = new A() {
//			
//			@Override
//			public void abc() {
//				System.out.printf("오버라이딩된함수 익명 \n");
//				
//			}
//		}; 
		
		c.cde(new A() {
			
			@Override
			public void abc() {
				System.out.printf("오버라이딩된함수 익명2 \n");
				
			}
		});

	}

}
