package exampleTest.chapter07;

import java.util.Objects;

public class Student2 implements Comparable<Student2>{

	private int number;
	private String name;
	private String subject;
	private int score;
	
	public Student2() {
		this(0,null,null,0);
	}

	public Student2(int number, String name, String subject, int score) {
		super();
		this.number = number;
		this.name = name;
		this.subject = subject;
		this.score = score;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(number));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student2 other = (Student2) obj;
		return number == other.number;
	}

	@Override
	public String toString() {
		return String.format("번호 : %d / 이름 : %s / 과목 : %s / 점수 : %d ", number,name,subject,score);
	}

	@Override
	public int compareTo(Student2 student2) {
		
		return this.number - student2.number;
	}
	
	





}
