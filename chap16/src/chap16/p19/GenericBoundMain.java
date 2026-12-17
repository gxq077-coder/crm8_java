package chap16.p19;

public class GenericBoundMain {

	public static void main(String[] args) {

		D<B> d1 = new D();
//		D<A> d1 = new D();
//		D<B> d2 = new D();
//		D<C> d3 = new D();
//		d1.setT(new Object());
//		d1.setT(new A());
		d1.setT(new B());
		d1.setT(new C());
		

	}

}
