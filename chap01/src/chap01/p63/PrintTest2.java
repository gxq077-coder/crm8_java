package chap01.p63;

public class PrintTest2 {

	//*String 자료형과의 ‘+’ 연산
	//-String + String = String
	//-String + 기본자료형 = String
	//-기본자료형+ String = String
	public static void main(String[] args) {
		int number = 3;
		String str = "화면";
		
		System.out.println(number);
		System.out.println(str);
		System.out.println(str+"출력");
		System.out.println(number+str+"출력");		

	}

}
