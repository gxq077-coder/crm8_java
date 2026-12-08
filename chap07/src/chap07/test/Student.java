package chap07.test;

public class Student {
	String name;
	int ban;
	String id;
	String gender;

	int kor;
	int eng;
	int math;
	
	//디폴트 생성자
	public Student() {
		// TODO Auto-generated constructor stub
	}

//매개변수있는 생성자
	public Student(String name, int ban, String id, String gender, int kor, int eng, int math) {
		super();
		this.name = name;
		this.ban = ban;
		this.id = id;
		this.gender = gender;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}
	
	
	public String getName() {
		return name;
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

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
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

	int total() {
		return kor + eng + math;
	}

	double average() {
		return total() / 3.0;
	}

	String grade() {
		double avg = average();
		String grade;

		if (avg >= 90) {
			grade = "A";
		} else if (avg >= 80) {
			grade = "B";
		} else if (avg >= 70) {
			grade = "C";
		} else if (avg >= 60) {
			grade = "D";
		} else {
			grade = "F";
		}
		return grade;
	}

	@Override
	public String toString() {
		String strdata = String.format("총점=%d 평균=%.2f 평점=%s", total(), average(), grade());
		return "Student [이름=" + name + " 님, 반=" + ban + ", 번호=" + id + "번, 성별=" + gender + "자, 국어=" + kor + "점, 영어="
		    + eng + "점, 수학=" + math + "점," + strdata + "]";
	}

}
