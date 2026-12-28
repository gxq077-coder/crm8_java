package exampleTest.chapter10.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
		if(id == 0) {
			System.out.println("올바른 번호를 입력해주세요.");
			return; 
		}
		Score score = new Score(name, id, kor, eng, math);
		
		for (Score score2 : sl) {
			if(score2.equals(score) == true) {
				System.out.println("번호가 중복되었습니다. 다시 입력해주십시오.");
				return; 
			}
		}
		sl.add(score); 
		System.out.println("입력성공");
	}
	
	
	//3. 특정 학생 검색
	public Object findStudent(String name) {
		
			if(name == null || name.trim().length() == 0) {
				return null;
			}
			List<Score> findStudent = new ArrayList<Score>();
			boolean findFlag = false; 
			for (Score score : sl) {
				if(score.getName().equals(name)) {
					findStudent.add(score);
					findFlag = true; 
				}
			}
			//찿는이름이 없으면 null리턴
			if(findFlag == false) {
				return null; 
			}
			return findStudent; 
		}

	
	//4. 특정 학생 삭제
	public String deleteStudent(String name) {
		if(name == null || name.trim().length() == 0) {
			return new String("삭제할 학생이름을 다시 입력해주세요.");
		}
		for (Score score : sl) {
			if(score.getName().equals(name)) {
				sl.remove(score);
				return String.format("%s 학생정보 삭제성공했습니다.", name);
			}
		}
		
		return "삭제할 학생이름이 보이지 않습니다."; 
	}

	
	//5. 특정 학생 정보 수정
	public String modifyStudent(String name, String modifyName ) {
		if(name == null || name.trim().length() == 0 ||
				modifyName == null || modifyName.trim().length() == 0) {
			return "찾을 학생이름과 수정할 노래제목 학생이름을 다시 입력해주세요.";
		}
		
		for (Score score : sl) {
			if(score.getName().equals(name)) {
				score.setName(modifyName);
				return String.format("%s를 %s로 수정완료했습니다.",name,modifyName);
			}
		}
		return String.format("%s제목을 찾지못했습니다.",name); 
	}
	//6. 총점 내림차순 정렬 및 석차 부여
	public double[] sstudentScorePrint() {
		return null;
		}
		
	public List<Score> descendingTotalRank() {
		Collections.sort(sl, new Comparator<Score>() {
			//음수,0,양수
			@Override
			public int compare(Score s1, Score s2) {
				int result = s2.getName().compareTo(s1.getName());
				if(result != 0) {
					return result; 
				}
				return s2.getName().compareTo(s1.getName());
			}
		});
		
		return sl; 
	
	}
	
	

	
	
}
