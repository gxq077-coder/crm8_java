package chap15.p15;

import java.awt.Toolkit;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		// 두가지일을 진행한다.
		//숫자를 0~4까지 출력. 1초 간격으로 진행.
		//비프음 소리를 1초간격으로 5번 출력한다.
		
		//3.Thread객체를 만든다.
		
		//4.동시에 실행한다.
		Thread myThread1 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				for (int i = 0; i < 5; i++) {
					Toolkit.getDefaultToolkit().beep();
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						System.out.println("인터럽트예외처리");
					}
				}
			}
		});
		
		Thread myThread2 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				for (int i = 0; i < 5; i++) {
					System.out.printf("땡 = %d \n", i);
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		});
		
		myThread1.start();
		myThread2.start();
		
		Thread mainThread = Thread.currentThread();
		mainThread.setName("메인스레드");
		System.out.printf("main getname() = %s \n",mainThread.getName());
		System.out.printf("실행중인 스레트 수 = %d \n",Thread.activeCount());
		
		System.out.println("The end!");
	}

}
