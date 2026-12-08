package chap06.p06;

public class Score {
	// 멤버변수
	String name;
	int ban;
	int no;
	boolean gender;
	int math;
	int kor;
	int sci;

	// 디폴트 생성자
	public Score() {
		// TODO Auto-generated constructor stub
	}

//매개변수있는 생성자

	public Score(String name, int ban, int no, boolean gender, int math, int kor, int sci) {
		super();
		this.name = name;
		this.ban = ban;
		this.no = no;
		this.gender = gender;
		this.math = math;
		this.kor = kor;
		this.sci = sci;
		System.out.println("매개변수있는 생성자.");
		
	//멤버함수(getter, setter추가)
	
	public String getName() {
		return name;
	}
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBan() {
		return ban;
	}

	public void setBan(int ban) {
		this.ban = ban;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public boolean isGender() {
		return gender;
	}

	public void setGender(boolean gender) {
		this.gender = gender;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getSci() {
		return sci;
	}

	public void setSci(int sci) {
		this.sci = sci;
	}

	// 멤버함수(계산:총점, 평균, 전체 출력)
	public int total() {
		return kor + math + sci;
	}

	public double average() {
		return (kor + math + sci) / 3.0;
	}

	@Override
	public String toString() {
		String strAvergage = String.format("%.2f", average());

		return "Score [" + name + ", " + ban + ", " + no + ", " + gender + ", " + math + ", " + kor + ", " + sci + ", "
		    + total() + ", " + strAvergage + "]";
	}

}
