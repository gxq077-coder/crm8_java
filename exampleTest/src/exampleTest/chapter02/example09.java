package exampleTest.chapter02;

import java.util.Scanner;

public class example09 {

    private static String gender;

		public static void main(String[] args) {

    	//3개의정수를입력받아입력받은수가모두같으면true, 아니면false를출력하세요
    	//입력데이터예시)- 입력1 : 5- 입력2 : -8- 입력3 :    	
    	
        // 1. 키보드로부터 입력받는다.
        Scanner scan = new Scanner(System.in);

        System.out.print("입력1 : ");
        String strNum1 = scan.nextLine();
        System.out.print("입력2 : ");
        String strNum2 = scan.nextLine();
        System.out.print("입력3 : ");
        String strNum3 = scan.nextLine();

        // 2. 입력받은 문자열을 숫자로 변환
        int num1 = Integer.parseInt(strNum1);
        int num2 = Integer.parseInt(strNum2);
        int num3 = Integer.parseInt(strNum3);
       
        
        //3. 성별구분
        String 	NumComp;

        if (num1 == num2 && num2 == num3 ) {
        	NumComp = "true";
        } else {
        	NumComp = "false";
        }
       
               
        // 3. 출력
       
//        System.out.printf("나이 : %d \n",age);
        System.out.printf("%s \n", NumComp);
        

        // 4. 종료
        scan.close();
        System.out.println("The end!");
    }

    
}