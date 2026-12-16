package chap15.p24;

public class PriortyMain {

	public static void main(String[] args) {
		//
		//
		for (int i = 0; i < 10; i++) {
			MyThread myThread = new MyThread();
			myThread.setName("스레드"+i);
			if (i == 9) {
				myThread.setPriority(Thread.MAX_PRIORITY);
			}
			myThread.start();
		}
		System.out.println("The end = 메인스레드종료");
	}

}
