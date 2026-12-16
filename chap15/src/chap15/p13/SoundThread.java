package chap15.p13;

//1. Thread를 상속받아라
public class SoundThread implements Runnable {
//2.오버라이딩을 진행한다.(main함수 == run함수)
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
		System.out.println("SoundThread 종료");
	}
}
