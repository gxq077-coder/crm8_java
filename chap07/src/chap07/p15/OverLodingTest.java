package chap07.p15;

public class OverLodingTest {

	public static void main(String[] args) {
		// 오버로딩규칙 : 함수명은 같고, 매개변수 타입과 갯수가 틀리면 문제가 없다.
		// 오버라이딩 규칙 : 상속때 나온다.
		OverLodingTest.print();
		OverLodingTest.print(10);
		OverLodingTest.print(10.345678);
		OverLodingTest.print(10, 45.345678);
		OverLodingTest.print(46.789, 70);
		
	}
	//함수명 print, 매개변수 : 0
	public static void print() {
		System.out.println("데이터가 없습니다.");
	}
//함수명 print, 매개변수 : 1(int)
	public static void print(int data) {
		System.out.printf("데이터 = %d \n",data);
	}
//함수명 print, 매개변수 : 1(double)
	public static void print(double data) {
		System.out.printf("데이터 = %.2f \n",data);
	}
//함수명 print, 매개변수 : 1(int,double)
	public static void print(int data1, double data2) {
		System.out.printf("data1 = %d, data2 = %.2f \n",data1, data2);
	}
//함수명 print, 매개변수 : 1(double,int)
	public static void print(double data1, int data2) {
		System.out.printf("data1 = %.2f, data2 = %d \n",data1, data2);
	}
	
	
	
	
	
	
	
}
