package chap10.p28;

public class AnimalTest {

	public static void main(String[] args) {

		Animal a = new Animal();
		System.out.println(a.toString());
		System.out.println(a);
		
		
		
//		
//		// 부모는 모든 자식의 번지를 받을수있다.
//		Animal a1 = new Cat(10,20); //cry() 오버라이딩 (인스턴스 메소드영역 오버라이드)
//		a1.cry(); // Animal.cry() => Cat.cry()
//		
//		Animal a2 = new Dog(10,20); 
//		a2.cry();
//		
//		Animal a3 = new Bird(10,20); 
//		a3.cry();
	}

}
