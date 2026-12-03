package chap02.p14;

public class IntegerTest {

	public static void main(String[] args) {
		// byte, short, int, long
		
		// byte = -128~127
		byte byteDate = -128;
		System.out.printf("byte byteDate = %d \n", byteDate);
		
		// short = -32768~32767
		short shortDate = 32767;
		System.out.printf("shortDate = %d \n", shortDate);
		
		// int = -2147483648~2147483647
		int intDate = -2147483648;
		System.out.printf("intDate = %d \n", intDate);
		
		// long = -9223372036854775808~9223372036854775807
		// long 에 해당되는 상수값은 뒤에 ~L을 표시한다.		
		long longDate = -9223372036854775808L;
		System.out.printf("longDate = %d \n", longDate);
		
		// 실수형 변수는  모든 정수값을 받는데 아무 문제없다.
		// float변수 = double상수값은 못받는다.	
					
		float floatData4 = 1234567890L;
		
		float floatData = 10.3f;
		System.out.printf("floatData = %f \n", floatData);
		
		double doubleData = 10;
		System.out.printf("doubleData = %f \n", doubleData);
		
		
		
		// 정수형 변수에 실값을 기억하면 문제가 발생한다.
		long longData2 = (long)10.1234;
		System.out.printf("longData2 = %d \n", longData2);
				
	}

}
