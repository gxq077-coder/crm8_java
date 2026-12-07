package chap07.p07;

public class Student {

	// 멤버변수
	String name;
	boolean gender;
	int ban;
	int num;
	double kor;
	double eng;
	double math;

	// 멤버함수

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isGender() {
		return gender;
	}

	public void setGender(boolean gender) {
		this.gender = gender;
	}

	public int getBan() {
		return ban;
	}

	public void setBan(int ban) {
		this.ban = ban;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public double getKor() {
		return kor;
	}

	public void setKor(double kor) {
		this.kor = kor;
	}

	public double getEng() {
		return eng;
	}

	public void setEng(double eng) {
		this.eng = eng;
	}

	public double getMath() {
		return math;
	}

	public void setMath(double math) {
		this.math = math;
	}

	// 멤버함수(총점,평균)

	public double total() {

		double total = kor + eng + math;

		//System.out.printf("총점 %.2f = %.1f + %.1f + %.1f \n", total, kor, eng, math);

		return total;
	}

	public double average() {

		double average = (kor + eng + math) / 3.0;

		//System.out.printf("평균 %.2f = (%.1f + %.1f + %.1f)/ 3 \n", average, kor, eng, math);

		return average;
	}

	@Override
	
	public String toString() {
		double avr = average();
		char grade = 'F';
		if (avr >= 90.0 ) {
			grade = 'A';
		} else if(avr >= 80.0){
			grade = 'B';
		} else if(avr >= 70.0){
			grade = 'C';
		} else if(avr >= 60.0){
			grade = 'D';
		} else {
			grade = 'F';
		}
	
		return "Student [" + name + ", " + gender + ", " + ban + ", " + num + ", " + kor + ", "
		    + eng + ", " + math + ", " + total() + ", " + average() +", "+ grade +"]";
	}
	
	
	

//String score = "1";
//switch (score) {
//case "1":
//	System.out.printf("%s => A학점 \n",score);
//	break; 
//case "2":
//	System.out.printf("%s => B학점 \n",score);
//	break;
//case "3":
//	System.out.printf("%s => C학점 \n",score);
//	break;
//case "4":
//	System.out.printf("%s => D학점 \n",score);
//	break;
//default:
//	System.out.printf("%s => F학점 \n",score);
//	break; 
//}
//
//System.out.println("The end");
	
	
}
