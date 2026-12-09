package chap10.p08;

public class Worker extends Human {

	int workerId;

	
	public Worker() {
		this(0,null,0);
	}

	public Worker(int workerId, String name, int age) {
		super(name,age);
		this.workerId = workerId;
	}
	
	public int getWorkerId() {
		return workerId;
	}
	
	public void setWorkerId(int workerId) {
		this.workerId = workerId;
	}

	@Override
	public String toString() {
		return "Worker [사번=" + workerId + ", 이름=" + getName() + ", 나이=" + getAge() + "]";
	}
	
	

	
}
