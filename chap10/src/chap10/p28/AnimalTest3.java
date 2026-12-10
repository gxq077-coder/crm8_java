package chap10.p28;

public class AnimalTest3 {

	public static void main(String[] args) {
		
		Object o1 = new Animal();
		Object o2 = new Bird();
		Object o3 = new Cat();
		Object o4 = new Dog();
		
		
		// Animal객체를 만들어서 m 멤버변수출력
		
		Animal a = new Animal();
		a.staticPrint();
		
//		Bird 객체를 만들어서 m 멤버 출력(부모.m, 자식.m)
		Bird b= new Bird();
		b.staticPrint();
//		System.out.printf("((Animal)bird = %d \n", ((Animal)bird).m);
		
////		 Animal a = new Bird() 부모참조변수 = 자식의 번지를 받는다.
////		 오버라이딩을 하게되면, a.cry() // 부모 cry() 자식의 cry()구현, 다형성구현
////		 a.m 자식.m 
		Animal a2 = new Bird();
		a.staticPrint();
		
//		 //자식 cry() 작동
////		a2.cry();
//		System.out.printf("a2.m = %d \n", a2.m);
////		System.out.printf("a2.m = %d \n", ((Bird)a2).m);

	}

}
