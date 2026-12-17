package chap15.p50;

public class MyThread extends Thread {
	@Override
	public void run() {
		//1. 스레드 실행도중에 3초간 슬립상태로 빠진다.
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			//2. 다른 스레드가 현재 스레드 슬립(3초간) 인터럽트를 발생시켜서 해제시킨다.
			System.out.printf("3초간 sleep중 인터럽트가 발생이되서, sleep상태가 해제됨.\n");
			for (long i = 0; i < 1_000_000_000_000_000_000L; i++) {
				
			}
			
		}
	}

}
