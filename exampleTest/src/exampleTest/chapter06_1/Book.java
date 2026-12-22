package exampleTest.chapter06_1;

import java.util.Objects;

public class Book implements Comparable<Book> {
	
	private String title;
	private String publisher;
	private String author;
	private int price;
	private double discountRate;
	
	public Book() {
		this(null,null,null,0,0.0);
	}

	public Book(String title, String publisher, String author) {
				this(title, publisher, author, 0, 0.0);
	}

	public Book(String title, String publisher, String author, int price, double discountRate) {
		super();
		this.title = title;
		this.publisher = publisher;
		this.author = author;
		this.price = price;
		this.discountRate = discountRate;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public double getDiscountRate() {
		return discountRate;
	}

	public void setDiscountRate(double discountRate) {
		this.discountRate = discountRate;
	}

	@Override
	public int hashCode() {
		return Objects.hash(title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return Objects.equals(title, other.title);
	}

	@Override
	public int compareTo(Book book) {
		 // 0, 양수, 음수
    return this.title.compareTo(book.title);
	}
	
	@Override
	public String toString() {
		return "Book [title=" + title + ", publisher=" + publisher + ", author=" + author + ", price=" + price
		    + ", discountRate=" + discountRate + "]";
	}

	public void inform() {
		System.out.printf("%s\n",toString());
	}
	
	
	
	//기준 제목(title)
	//문자열 비교는 compareTo로 비교
}


