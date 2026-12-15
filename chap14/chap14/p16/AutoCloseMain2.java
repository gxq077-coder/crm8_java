package chap14.p16;

public class AutoCloseMain2 {

	public static void main(String[] args) {
		// 자원해제

		A a = null;

		try (A a1 = new A("특정파일")) {

			System.out.printf("%s \n", a1.toString());
			a1.printResource();
		} catch (Exception e) {
			System.out.println("예외발생");
		}
	}

}
