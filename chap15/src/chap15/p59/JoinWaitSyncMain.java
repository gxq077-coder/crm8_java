package chap15.p59;

public class JoinWaitSyncMain {

	public static void main(String[] args) {
	//1.공유데이터객체생성
	//1.공유데이터객체생성
			ShareData sd = new ShareData(0);
			//2.공유데이터자원을 활용하는 두개스레드생성(3번방식)
			Thread t1 = new Thread() {
				@Override
				public void run() {
					for (int i = 0; i < 10; i++) {
						try {
							sd.inputData(i+1);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}
			};
			Thread t2 = new Thread() {
				@Override
				public void run() {
					for (int i = 0; i < 10; i++) {
						try {
							sd.outputData();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}
			};
			t1.start();
			t2.start(); 
			System.out.println("메인스레드 종료");
		}

}
