package exampleTest.chapter02;

import java.util.Scanner;

public class example07 {
	
	//국어, 영어, 수학에대한점수를키보드를이용해정수로입력받고, 세과목에대한합계와평균을구하세요.
	//세과목의점수와평균을가지고합격여부를처리하는데
	//세과목점수가각각40점이상이면서평균이60점이상일때“합격”, 아니라면“불합격”을출력하세요
	
	//입력데이터예시)- 국어: 60- 영어: 80- 수학: 40
	
    public static void main(String[] args) {

        // 1. 키보드로부터 입력받는다.
        Scanner scan = new Scanner(System.in);

        System.out.print("- 국어:");
        String strKor = scan.nextLine();
        System.out.print("- 영어:");
        String strEng = scan.nextLine();
        System.out.print("- 수학:");
        String strMath = scan.nextLine();

        // 2. 입력받은 문자열을 숫자로 변환
        int kor = Integer.parseInt(strKor);
        int eng = Integer.parseInt(strEng);
        int math = Integer.parseInt(strMath);
        
        // 5. 출력
       
        System.out.printf("국어 : %s \n", kor);
        System.out.printf("국어 : %s \n", eng);
        System.out.printf("국어 : %s \n", math);
        System.out.printf("합계 : %s \n", total);
        System.out.printf("평균 : %.2f \n", average);
        System.out.printf("%s", pass);
        

        // 4. 종료
        scan.close();
        System.out.println("The end!");
    }
  //3. 총점 
    public int total(int kor, int eng, int math) {
    	return kor + eng + math;
    }   
    
    //4. 평균
    public double average(double kor, double eng, double math) {
    	return (kor + eng + math) / 3.0;
    }  
    
    //5. 합격
    public String pass() {
    	int math = 0;
			int eng = 0;
			int average = 0;
			int kor = 0;
			if (kor >= 40 && eng >= 40 && math >= 40 && average >= 60) {
    		return "합격";			
			} else {
				return "불합격";
		}
    }   
    
    
    
}