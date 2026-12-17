package chap15.p59;

public class ShareData {
	private boolean isEmpty = true;
	private int data; 
	public ShareData(int data) {
		this.data = data;
	}
	public synchronized void inputData(int data) throws InterruptedException {
		//조건이 아니면 대기상태.(빵접시에 빵이 있으면 멈춰!!)
		if (!isEmpty) {
			//상대스레드가 나를 깨우지 않으면 무한대기상태
			wait();
		}
		//조건이 맞으면 실행.(빵이없으면 빵을 만든다.)
		this.data = data;
		System.out.printf("입력데이터:%d\n",data);
		this.isEmpty = false;
		//다른스레드의 wait()상태를 깨운다.
		notify();
	}
	public synchronized  void outputData() throws InterruptedException {
	//조건이 아니면 대기상태.(빵접시에 빵이 없으면 멈춰!!)
			if (isEmpty) {
				wait();
			}
			System.out.printf("출력데이터:%d\n",data);
			this.data = 0; 
			this.isEmpty = true;
			notify();
	}
}
