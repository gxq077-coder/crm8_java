package chap15.p50;

public class ThreadSleepMain {

	public static void main(String[] args) throws InterruptedException {
		//1.thread객체를 생성한다.
		MyThread thread = new MyThread();
		thread.setName("나의스레드");
		//2.스레드 실행
		thread.start();
		//3.메인스레드를 0.1초 동안 sleep 상태로 설정
		// 메인스레드는 0.1초 동안 time-wating빠지다가 Runnable상태로 변경.
		// myThread 3초동안 time-wating중에 0.1 -> 2.9ch 남은상태.
		
		Thread.sleep(100);
		System.out.printf("스레드이름 : %s 스레드상태 : %s \n", thread.getName(), thread.getState());
		
		//4.메인스레드에서 2.9초가 남아서 time-wating 상태의 myThread를 인터럽트 발생시킴
		thread.interrupt();
		Thread.sleep(100);
		Thread.sleep(100);
		System.out.printf("스레드이름 : %s 스레드상태 : %s \n", thread.getName(), thread.getState());
	}

}
