package exampleTest.chapter02;

import java.util.Scanner;

public class example10 {

    private static String gender;

		public static void main(String[] args) {

    	//A, B, C 사원의 연봉을입력받고각사원의연봉과인센티브를포함한연봉을계산하여출력하세요.
			//인센티브포함급여가3000만원이상이면“3000 이상“, 미만이면“3000 미만”을출력하세요.
			//(A 사원의인센티브: 0.4 / B 사원의 인센티브: 없음/ C 사원의인센티브: 0.15)
    	//입력데이터예시)- A 사원연봉: 2500- B 사원연봉: 2900- C 사원연봉: 2600    	
    	
        // 1. 키보드로부터 입력받는다.
        Scanner scan = new Scanner(System.in);

        System.out.print("A사원의 연봉 : ");
        String strNum1 = scan.nextLine();
        System.out.print("B사원의 연봉 : ");
        String strNum2 = scan.nextLine();
        System.out.print("C사원의 연봉 : ");
        String strNum3 = scan.nextLine();
        

        // 2. 입력받은 문자열을 숫자로 변환
        int num1 = Integer.parseInt(strNum1);
        int num2 = Integer.parseInt(strNum2);
        int num3 = Integer.parseInt(strNum3);
       
        
        //3. 포함연봉
        double num1Total = num1 +(num1 * 0.4);
        double num2Total = num2 +(num2 * 0.0);
        double num3Total = num3 +(num3 * 0.15);
        
        //4.연봉 단계
        
        public double sGrade() {
        	
        }

        
        
       
               
        // 3. 출력
       
//        System.out.printf("나이 : %d \n",age);
        System.out.printf("%s \n", NumComp);
        

        // 4. 종료
        scan.close();
        System.out.println("The end!");
    }

    
}