package exampleTest.chapter06_1;

public class Run2 {

	public static void main(String[] args) {

		Book book1 = new Book("객체지향의 사실과 오해","조영호","위키북스",25000,0.1);
		Book book2 = new Book("클린 코드","로버트 C.마틴","인사이트",38000,0.15);
		Book book3 = new Book("실용주의 프로그래머","앤드류 헌트","인사이트",335000,0.15);
		Book book4 = new Book("하이미디어 개요","풀스텍","java");
		

		book1.inform();
		book2.inform();
		book3.inform();
		book4.inform();

	}

}
