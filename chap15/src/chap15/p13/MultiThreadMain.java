package chap15.p13;

import java.awt.Toolkit;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		// 두가지일을 진행한다.
		//숫자를 0~4까지 출력. 1초 간격으로 진행.
		//비프음 소리를 1초간격으로 5번 출력한다.
		
		//3.Thread객체를 만든다.
		Runnable run1 = new BeepThread();
		Runnable run2 = new SoundThread();
				
		//4.동시에 실행한다.
		Thread myThread1 = new Thread(run1);
		Thread myThread2 = new Thread(run2);
		//5.데몬스레드 설정
		myThread1.setDaemon(true);
		myThread2.setDaemon(true);
		
		myThread1.start();
		myThread2.start();
		
		//메인스레드 3초 멈춤
		Thread.sleep(3000);
		System.out.println("메인스레드 종료!");
	}

}
