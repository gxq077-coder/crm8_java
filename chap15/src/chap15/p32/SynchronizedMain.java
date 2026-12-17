package chap15.p32;

public class SynchronizedMain {

	public static void main(String[] args) throws InterruptedException {
		// 1.공유객체를 생성
		ShareData shareData = new ShareData();
		
		// 2.두개의 스레드를 생성
		PlusThread pt1 = new PlusThread(shareData);
		pt1.setName("스레드1");
		PlusThread pt2 = new PlusThread(shareData);
		pt2.setName("스레드2");

		// 3.첫번째스레드를 실행
		pt1.start();
		
		// 4.시간차간격을 설정해서 문제점을 발생한다.
		Thread.sleep(1000);
		
		// 5.첫번째스레드를 실행
		pt2.start();
		
		System.out.println("메인스레드 종료");
		
	}

}
