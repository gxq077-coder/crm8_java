package exampleTest.chapter10.view;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import exampleTest.chapter10.controller.ScoreController;
import exampleTest.chapter10.model.Score;

public class ScoreView {
	//멤버변수	
	private ScoreController sc;
	private Scanner scan;
	
	//생성자
	public ScoreView() {
		sc = new ScoreController();
		scan = new Scanner(System.in);
	}
	//멤버함수 : 성적 관리 메뉴
	public void scoreMenu() {
		boolean exitFlag = false;

		while (!exitFlag) {
			// 1. 메뉴 출력
			System.out.printf("\n=====***** 학생 성적 관리 메뉴 *****=====\n"
					+ "1. 학생 정보 추가\n" + "2. 전체 학생 목록 출력\n" + "3. 특정 학생 검색\n"
					+ "4. 특정 학생 삭제\n" + "5. 특정 학생 정보 수정\n"
					+ "6. 총점 내림차순 정렬 및 석차 부여\n" + "7. 예제 학생 5명 추가\n"
					+ "9. 프로그램 종료\n");

			try {
				// 2. 메뉴 번호 입력
				System.out.print("메뉴 번호 선택 : >>  ");
				int no = Integer.parseInt(scan.nextLine().trim());

				// 3. 입력받은 번호에 따라 기능 실행
				switch (no) {
				case 1:
					insertStudent();
					break;
				case 2:
					printAllStudent();
					break;
				case 3:
					findStudent();
					break;
				case 4:
					deleteStudent();
					break;
				case 5:
					modifyStudent();
					break;
				case 6:
					descendingTotalRank();
					break;
				case 7:
					sc.insertSampleStudents();
					break;
				case 9:
					System.out.println("프로그램을 종료합니다.");
					exitFlag = true;
					break;
				default:
					System.out.println("잘못된 번호입니다.");
					break;
				}
			} catch (NumberFormatException e) {
				System.out.println("번호와 점수는 정수로 입력해주세요.");
			} catch (NoSuchElementException e) {
				exitFlag = true;
			}
		}
	}

	//1. 학생 정보 추가
	private void insertStudent() {
		System.out.print("이름:");
		String name = scan.nextLine();
		System.out.print("번호:");
		int id = Integer.parseInt(scan.nextLine().trim());
		System.out.print("국어 점수:");
		int kor = Integer.parseInt(scan.nextLine().trim());
		System.out.print("영어 점수:");
		int eng = Integer.parseInt(scan.nextLine().trim());
		System.out.print("수학 점수:");
		int math = Integer.parseInt(scan.nextLine().trim());
		sc.insertStudent(name, id, kor, eng, math);
	}

	//2. 전체 학생 목록 출력
	private void printAllStudent() {
		List<Score> students = sc.getAllStudents();
		if (students.isEmpty()) {
			System.out.println("등록된 학생이 없습니다.");
			return;
		}

		for (Score score : students) {
			System.out.println(score);
		}
	}

	//3. 특정 학생 검색
	private void findStudent() {
		System.out.print("찾을 학생이름>>");
		String name = scan.nextLine();
		List<Score> findStudent = sc.findStudent(name);

		if (findStudent == null) {
			System.out.println("해당 이름의 학생을 찾지 못했습니다.");
			return;
		}
		
		for (Score score : findStudent) {
			System.out.println(score.toString());
			
		}
	}
	//4. 특정 학생 삭제
	private void deleteStudent() {
		System.out.print("삭제할 학생이름>>");
		String name = scan.nextLine();
		String returnMessage = sc.deleteStudent(name);
		System.out.println(returnMessage);
	}
	//5. 특정 학생 정보 수정
	private void modifyStudent() {
		System.out.print("찾을 학생이름>>");
		String name = scan.nextLine();
		System.out.print("수정할 학생이름>>");
		String modifyName = scan.nextLine();
		String message = sc.modifyStudent(name, modifyName);
		System.out.println(message);
	}
	//6. 총점 내림차순 정렬 및 석차 부여
	private void descendingTotalRank() {
		List<Score> students = sc.descendingTotalRank();
		if (students.isEmpty()) {
			System.out.println("등록된 학생이 없습니다.");
			return;
		}

		int rank = 1;
		for (int i = 0; i < students.size(); i++) {
			Score score = students.get(i);
			// 총점이 같으면 앞 학생의 석차를 그대로 사용한다.
			if (i > 0 && score.getTotal() != students.get(i - 1).getTotal()) {
				rank = i + 1;
			}
			System.out.printf("%s, 석차 %d등%n", score, rank);
		}
	}
}
