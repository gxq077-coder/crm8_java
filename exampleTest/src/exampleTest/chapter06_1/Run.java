package exampleTest.chapter06_1;

public class Run {

	public static void main(String[] args) {
		//객체생성
		Product product = new Product(0001,"모나미볼펜","모나미",1000);
		Product product1 = new Product(0002,"아이폰16","애플",1000000);
		Product product2 = new Product(0003,"갤럭시s25","삼성",1350000);
		Product product3 = new Product(0004,"m.2 ssd 512gb","sk",1350000);
		
		//인포메이션 함수
		product.infomation();
		product1.infomation();
		product2.infomation();
		product3.infomation();
		
	}

	

}
