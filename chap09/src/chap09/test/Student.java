package chap09.test;

public class Student {

	//멤버변수선언
	//인스턴스멤버변수
	private String name;
	private int kor;
	private int eng;
	private int math;
	
	//정적멤버변수
	public static String schooName;
	public static int count = 0;
	
	//생성자 
	
		
	public Student() {
		this("nall", 0, 0, 0);
	}
	

	public Student(String name, int kor, int eng, int math) {
		super();
		Student.count++;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}
	
	//멤버함수
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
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


	public static String getSchooName() {
		return schooName;
	}


	public static void setSchooName(String schooName) {
		Student.schooName = schooName;
	}

	
	
	int total(){
		return kor + eng +math;
	}
	
	
	double average() {
		return total()/3.0;
	}

	@Override
	public String toString() {
		
		return "Student [name=" + name + ", kor=" + kor + ", eng=" + eng + ", math=" + math + ", total()=" + total()
		    + ", average()=" + average() + "]";
	}
	
	
	
	
}
