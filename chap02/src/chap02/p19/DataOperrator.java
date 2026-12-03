package chap02.p19;

public class DataOperrator {

	public static void main(String[] args) {
		// bint = byte +byte (-128~127)
		byte byteData1 = 10;
		byte byteData2 = 20;
		int intSum = byteData1 + byteData2;
		System.out.printf("%d = %d + %d \n",intSum,byteData2, byteData1 );
		
		// int = short + short (-32768~32767)
		byte shortData1 = 10;
		byte shortData2 = 20;
		int intSum2 = shortData1 + shortData2;
		System.out.printf("%d = %d + %d \n",intSum2,shortData2, shortData1 );
		
		// int = int / int ,  3 = 10/3
		// 자바스크립트에서는 3.33333 = 10/3		
		float floatData = 10 / 3.0f;
		System.out.printf("%f = %d / %d \n",floatData,10,3 );
		
		// 
		// 
		// 

	}

}
