package chap05.p28;

public class MainArguments {

	public static void main(String[] args) {
		
		String str = "홍길동"; 
		
		if (args.length == 0) {
			System.out.println("출력할내용이없습니다.");
			return;
		} 
			for (int i = 0; i < args.length; i++) {
				System.out.printf("args[%d] = %s \n", i, args[i]);
			}
		}


}
