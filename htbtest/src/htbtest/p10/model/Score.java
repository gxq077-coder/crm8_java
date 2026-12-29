package exampleTest.chapter10.model;

import java.util.Locale;
import java.util.Objects;

public class Score implements Comparable<Score>{
	//멤변
	private String name;
	private int id;
	private int kor;
	private int eng;
	private int math;
	
	
	
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Score() {
		this(null,0,0,0,0);
	}

	public Score(String name, int id, int kor, int eng, int math) {
		super();
		this.name = name;
		this.id = id;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}
	
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	// 세 과목 점수의 합계와 평균
	public int getTotal() {
		return kor + eng + math;
	}

	public double getAverage() {
		return getTotal() / 3.0;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(id));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Score other = (Score) obj;
		return id == other.id;
	}

	@Override
	public String toString() {
		return String.format(Locale.ROOT, "StudentModel [%s,%d,%d,%d,%d] 총점 %d, 평균 %.2f",
				name, id, kor, eng, math, getTotal(), getAverage());
	}

	@Override
	public int compareTo(Score score) {
		
		return Integer.compare(this.id, score.id);
	}
	
	
	
}
