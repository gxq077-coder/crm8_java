package exampleTest.chapter09.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chapter09.controller.MusicController;
import exampleTest.chapter09.model.Music;

public class MusicView {

	// 멤버변수
	private MusicController mc;
	private Scanner scan;

	// 생성자
	public MusicView() {
		mc = new MusicController();
		scan = new Scanner(System.in);
	}

	// 멤버함수 : 음악 관리 메뉴
	public void musicMenu() {

		boolean exitFlag = false;

		while (!exitFlag) {

			// 1. 메뉴 출력
			System.out.printf("\n===== 음악 관리 프로그램 =====\n" + "1. 마지막 위치에 곡 추가\n" + "2. 첫 위치에 곡 추가\n" + "3. 전체 곡 목록 출력\n"
			    + "4. 특정 곡 검색\n" + "5. 특정 곡 삭제\n" + "6. 특정 곡 정보 수정\n" + "7. 곡명 오름차순 정렬\n" + "8. 가수명 내림차순 정렬\n" + "9. 종료\n");

			// 2. 메뉴 번호 입력
			System.out.print("메뉴 선택: ");
			int no = Integer.parseInt(scan.nextLine());

			// 3. 입력받은 번호에 따라 기능 실행
			switch (no) {

			case 1:
				// System.out.printf("1. 마지막 위치에 곡 추가===\n");
				insertLastMusic();
				break;

			case 2:
				// System.out.printf("2. 첫 위치에 곡 추가===\n");
				insertFirstMusic();
				break;

			case 3:
				//System.out.printf("3. 전체 곡 목록 출력===\n");
				printAllMusic();
				break;

			case 4:
				//System.out.printf("4. 특정 곡 검색===\n");
				findTitleMusic();
				break;

			case 5:
				//System.out.printf("5. 특정 곡 삭제===\n");
				deleteTitleMusic();
				break;

			case 6:
				//System.out.printf("6. 특정 곡 정보 수정===\n");
				modifyTitleMusic();
				break;

			case 7:
				//System.out.printf("7. 곡명 오름차순 정렬===\n");
				ascendingTitleMusic();
				break;

			case 8:
				//System.out.printf("8. 가수명 내림차순 정렬===\n");
				descendingSingerMusic();
				break;

			case 9:
				System.out.printf("9. 종료===\n");
				exitFlag = true;
				break;

			default:
				System.out.printf("잘못된 번호입니다.\n");
				break;
			}
		}

	}

	

	// 1. 마지막 위치에 곡 추가(노래제목, 가수입력)
	private void insertLastMusic() {
		System.out.print("title:");
		String title = scan.nextLine();

		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertLastMusic(title, singer);
	}

	// 2. 첫 위치에 곡 추가
	private void insertFirstMusic() {
		System.out.print("title:");
		String title = scan.nextLine();

		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertFirstMusic(title, singer);
	}

	// 3. 전체 곡 목록 출력
	private void printAllMusic() {
		List<Music> ls = mc.getLs();
		for (Music music : ls) {
			System.out.println(music.toString());
		}

	}
	//4. 특정 곡 검색
	private void findTitleMusic() {
		System.out.print("찾을 노래제목>>");
		String title = scan.nextLine();
		List<Music> findMusicList = mc.findTitleMusic(title);

		if (findMusicList == null) {
			System.out.println("곡을 잘못입력했던지 찾는곳이 없습니다.");
			return;
		}
		
		for (Music music : findMusicList) {
			System.out.println(music.toString());
			
		}
	}
	

	// 5. 특정 곡 삭제
	private void deleteTitleMusic() {
		System.out.print("삭제할 노래제목>>");
		String title = scan.nextLine();
		String returnMessage = mc.deleteTitleMusic(title);
		System.out.println(returnMessage);
	}

	// 6. 특정 곡 정보 수정
	private void modifyTitleMusic() {
		System.out.print("찾을 노래제목>>");
		String title = scan.nextLine();
		System.out.print("수정할 노래제목>>");
		String modifyTitle = scan.nextLine();
		String message = mc.modifyTitleMusic(title, modifyTitle);
		System.out.println(message);

	}

	// 7. 곡명 오름차순 정렬
	private void ascendingTitleMusic() {
		List<Music> ls = mc.ascendingTitleMusic();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}

	// 8. 가수명 내림차순 정렬
	private void descendingSingerMusic() {
		List<Music> ls = mc.desendingSingerMusic();
		for (Music music : ls) {
			System.out.println(music.toString());
		}

		
	}
	
	
	
	
}