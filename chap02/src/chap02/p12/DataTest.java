package chap02.p12;

public class DataTest {

	public static void main(String[] args) {
		// 실수형범위 한도 테스트(float): 소수점 대략 7자리 정밀도
		float fData = 1.12345678901234567890f;
		System.out.printf("fData = %f \n",fData );
		
		
		double dData = 1.12345678901234567890;
		System.out.printf("dData = %.30f \n",dData );
		
		
		
	}

}
