package exampleTest.chapter05;

public class Example01 {

	public static void main(String[] args) {
		//길이가 10인 배열을 선언하고 1부터 10까지의 값을 반복문을 이용하여
		//순서대로 배열인덱스에 넣은 후 그 값을 출력하세요.
			
		//배열선언 (사이즈:10)
		int[] intArray = new int[10];
		
		//반복문을 이용해서 1부터 10까지의 값을 입력
		for (int i = 0; i < intArray.length; i++) {
			intArray[i]= i + 1;
		}

		//반복문을 이용하여 배열내용을 출력하시오
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("%d ", i, intArray[i]);
		}
	
		System.out.println("the end");
		
	}
	

}
