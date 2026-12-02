package chap02.p03;

public class DataTest {

	public static void main(String[] args) {
		
//		정수형변수에 나이값을 저장하기
		int age = 30;
//		문자열 객체 참조변수에 "홍길동" 문자열 객체를 저장한다.
		String name = new String("홍길동");
		
//		정수형변수와 문자열 객체참조변수를 출력하시오
		System.out.printf("나이는 %d이고, 이름은 %s입니다.\n", age, name);
		
//		문자열 객체참조변수에 저장되어 있는 주소를 출력 system.identityHashCode()
		int nameAddress = System.identityHashCode(name);
		System.out.printf("name의 문자열 객체참조 변수에 저장된 주소 %d입니다.", nameAddress);		
		
	}

}
