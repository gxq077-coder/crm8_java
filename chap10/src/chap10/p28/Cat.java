package chap10.p28;

public class Cat extends Animal {

  //멤변(인멤,정멤)
	private int catCount;
	
  //생성자(디생,매생,this통합,부모생성자책임)
	public Cat() {
		this(0,0);
	}

	public Cat(int birdCount,int animalCount) {
		super(animalCount);
		this.catCount = birdCount;
	}

	//멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)
	
	public int getBirdCount() {
		return catCount;
	}

	public void setBirdCount(int birdCount) {
		this.catCount = birdCount;
	}

	@Override
	public String toString() {
		String strData = String.format("animalCount = %d", this.getAnimalCount());
		return "Cat [catCount=" + catCount +","+strData+"]";
	}

	@Override
	public void cry() {
		System.out.println("야옹~~~~~~~~~");
		
	}
	 
	
	
	
}
