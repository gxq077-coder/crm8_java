package chap13.p04;

import chap13.p04.A.InnerA;

public class InnerMain {

	public static void main(String[] args) {
		// A객체를 생성한다.
		// A 클래스 안에 있는 InnerA클래스 (인스턴스멤버클래스)를 사용해보자
		//1.outer class 객체를 먼저 만든다. A a = new A(10);
		//2.a객체를 이용해서 inner class 객체를 만든다.
		//A.InnerA innera = a.new InnerA(0);
		A a = new A(10);
		System.out.printf("a.tostring() = %s \n", a.toString());
		
		//InnerA innerA = new InnerA();
		A.InnerA innera = a.new InnerA();
		innera.bcd();

	}

}
