package exampleTest.chapter06_1;

import java.util.Objects;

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
	
	public Product(int productNo, String productName, String brand, int price) {
		super();
		this.productNo = productNo;
		this.productName = productName;
		this.brand = brand;
		this.price = price;
	}


	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString)) information
	
	public int getProductNo() {
		return productNo;
	}

	public void setProductNo(int productNo) {
		this.productNo = productNo;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}


	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(brand), Integer.valueOf(price), productName, Integer.valueOf(productNo));
	}


	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return brand == other.brand && price == other.price && Objects.equals(productName, other.productName)
		    && productNo == other.productNo;
	}

	@Override
	public String toString() {
		return "Product [productNo=" + productNo + ", productName=" + productName + ", brand=" + brand + ", price=" + price
		    + "]";
	}

	@Override
	public int compareTo(Product product) {
		
		return this.productNo - product.productNo;
	}

	public void infomation() {
		System.out.printf("%s\n",toString());
	}
		
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	//이너인터페이스(정적 이너인터페이스)
	
}
