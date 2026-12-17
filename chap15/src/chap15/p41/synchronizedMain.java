package chap15.p41;

public class synchronizedMain {

	public static void main(String[] args) {
		// 1. 공유데이터 객체 생성
		ShareData shareData = new ShareData();
		
		//
		Runnable run1 = new Runnable() {
			@Override
			public void run() {
				shareData.abc();
			}
		};
		Runnable run2 = new Runnable() {
			@Override
			public void run() {
				shareData.bcd();
			}
		};
		Runnable run3 = new Runnable() {
			@Override
			public void run() {
				shareData.cde();
			}
		};
		//3.스레드를 시작한다.
		Thread th1 = new Thread(run1);
		Thread th2 = new Thread(run2);
		Thread th3 = new Thread(run3);

		th1.start();
		th2.start();
		th3.start();
		
		System.out.println("메인스레드종료");

	}

}
