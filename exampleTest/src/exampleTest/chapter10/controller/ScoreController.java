package exampleTest.chapter10.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import exampleTest.chapter07_2.model.Student;
import exampleTest.chapter09.model.Music;
import exampleTest.chapter10.model.Score;

public class ScoreController {
//멤변
	private List<Score> sl;
		//생성자
	public ScoreController() {
		this.sl = new ArrayList<Score>();
	}
  //멤함(연산)
	//1. 학생 정보 추가
	public void insertStudent(String name,int id,int kor,int eng,int math) {
		if (id <= 0) {
			System.out.println("올바른 번호를 입력해주세요.");
			return; 
		}
		if (name == null || name.trim().isEmpty()) {
			System.out.println("이름을 입력해주세요.");
			return;
		}
		if (kor < 0 || kor > 100 || eng < 0 || eng > 100 || math < 0 || math > 100) {
			System.out.println("점수는 0부터 100까지 입력해주세요.");
			return;
		}
		Score score = new Score(name.trim(), id, kor, eng, math);
		
		for (Score score2 : sl) {
			if (score2.equals(score)) {
				System.out.println("번호가 중복되었습니다. 다시 입력해주십시오.");
				return; 
			}
		}
		sl.add(score); 
		System.out.println("입력성공");
	}
	
	
	//2. 전체 학생 목록 조회
	public List<Score> getAllStudents() {
		return new ArrayList<Score>(sl);
	}

	//3. 특정 학생 검색
	public List<Score> findStudent(String name) {
		if (name == null || name.trim().isEmpty()) {
			return null;
		}

		List<Score> findStudent = new ArrayList<Score>();
		for (Score score : sl) {
			if (score.getName().equals(name.trim())) {
				findStudent.add(score);
			}
		}
		return findStudent.isEmpty() ? null : findStudent;
	}

	//4. 특정 학생 삭제
	public String deleteStudent(String name) {
		if(name == null || name.trim().length() == 0) {
			return "삭제할 학생이름을 다시 입력해주세요.";
		}
		Iterator<Score> iterator = sl.iterator();
		while (iterator.hasNext()) {
			Score score = iterator.next();
			if (score.getName().equals(name.trim())) {
				iterator.remove();
				return String.format("%s 학생정보 삭제성공했습니다.", name);
			}
		}
		
		return "삭제할 학생이름이 보이지 않습니다."; 
	}

	
	//5. 특정 학생 정보 수정
	public String modifyStudent(String name, String modifyName ) {
		if(name == null || name.trim().length() == 0 ||
				modifyName == null || modifyName.trim().length() == 0) {
			return "찾을 학생이름과 수정할 학생이름을 다시 입력해주세요.";
		}
		
		for (Score score : sl) {
			if (score.getName().equals(name.trim())) {
				score.setName(modifyName.trim());
				return String.format("%s를 %s로 수정완료했습니다.",name,modifyName);
			}
		}
		return String.format("%s 학생을 찾지 못했습니다.", name); 
	}
	//6. 총점 내림차순 정렬
	public List<Score> descendingTotalRank() {
		Collections.sort(sl, new Comparator<Score>() {
			@Override
			public int compare(Score s1, Score s2) {
				return Integer.compare(s2.getTotal(), s1.getTotal());
			}
		});
		return getAllStudents();
	}

	//7. 예제 학생 5명 추가 (이름, 번호, 국어, 영어, 수학)
//	public void insertSampleStudents() {
//		insertStudent("홍길동", 101, 88, 90, 92);
//		insertStudent("청길동", 102, 98, 96, 97);
//		insertStudent("적길동", 103, 85, 95, 90);
//		insertStudent("남길동", 104, 78, 82, 86);
//		insertStudent("백길동", 105, 93, 88, 94);
//	}
}
