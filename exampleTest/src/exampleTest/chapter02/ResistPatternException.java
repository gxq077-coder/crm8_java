package exampleTest.chapter02;

public class ResistPatternException extends Exception {
	
	public ResistPatternException() {
		this("주민번호예외발생");
	}

	public ResistPatternException(String message) {
		super(message);
	}
	

}
