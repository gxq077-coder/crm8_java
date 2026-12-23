package exampleTest.chapter08.controller;

import java.util.ArrayList;
import java.util.List;

import exampleTest.chapter08.model.Book;

public class BookController {
	//멤변
	private List<Book> ls;
	public static final int CUT_LINE = 30;
	//생성자
	public BookController() {
		ls = new ArrayList<Book>();
	}
	//겟터
	public List<Book> getLs() {
		return ls;
	}
	//멤버함수(뷰요청-> 데이터를 가지고 연산하고 -> 뷰리턴)
	public void bookLoad() {
		ls.add(new Book(1, "자바의 정석", "IT", 45));
		ls.add(new Book(2, "혼공 C언어", "IT", 15));
		ls.add(new Book(3, "피프티 피플", "소설", 50));
		ls.add(new Book(4, "꿈 백화점", "소설", 35));
		ls.add(new Book(5, "삼국지", "역사", 10));
		ls.add(new Book(6, "우리가 좋아하는 자바", "IT", 60));
		
	}
	//3. 도서정보렌트총계요청
	public int bookRentTotal() {
		int total = 0;
		for (Book book : ls) {
			total = total + book.getRentCount();
		}
		
		return total;
	}
	
	//3. 도서정보렌트평균요청
	public double bookRentAverage() {
		return (double)this.bookRentTotal() / ls.size();
	}
	
	//4. 도서정보등급요청
	public String[] bookGrade() {
		String[] gradeArray = new String[ls.size()];
		for (int i = 0; i < ls.size(); i++) {
			Book book = ls.get(i);
			if (book.getRentCount() >= CUT_LINE) {
				gradeArray[i] = String.format("%s Best Seller", book.getTitle());
			} else {
				gradeArray[i] = String.format("%s 일반도서", book.getTitle());
			}
		}
		
		return gradeArray;
		
	}
	//5.도서검색 요청
	public List<Book> bookSearch(String title){
		List<Book> searchList = new ArrayList<Book>();
	   for (Book book : ls) {
			if (book.getTitle().contains(title)) {
				searchList.add(book);
			}
		}
	   return searchList;
	}
	
}


















