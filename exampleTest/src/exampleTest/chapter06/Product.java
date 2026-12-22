package exampleTest.chapter06;

public class Product implements Comparable<Product> {

	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	//상품번호, 상품명, 브랜드, 가격
	private int productNo;
	private String productName;
	private String brand;
	private int price;

	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Product() {
		this(0,null,null,0);
	}
	
	
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString)) information
	
	public Product(int productNo, String productName, String brand, int price) {
		super();
		this.productNo = productNo;
		this.productName = productName;
		this.brand = brand;
		this.price = price;
	}


	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Product)) {
			return false;
		}
		Product product = (Product) obj;
		return this.productNo == product.productNo;
	}

	

	@Override
	public String toString() {
		return "Product [productNo=" + productNo + ", productName=" + productName + ", brand=" + brand + ", price=" + price
		    + "]";
	}

	public void information() {
		 System.out.printf("%s\n",this.toString());
	}

	@Override
	public int compareTo(Product product) {
		//0,양수,음수
		return this.productNo - product.productNo;
	}
	
	
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	//이너인터페이스(정적 이너인터페이스)
	
}
