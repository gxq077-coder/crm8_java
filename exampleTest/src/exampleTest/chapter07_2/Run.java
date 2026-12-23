package exampleTest.chapter07_2;

import exampleTest.chapter07_2.view.StudentView;

public class Run {

	public static void main(String[] args) {
		//화면객체를 생성하고 실행한다.
		StudentView sv = new StudentView();
		sv.studentMenu();
		System.out.println("프로그램이 종료되었습니다.");
		
	}

}
