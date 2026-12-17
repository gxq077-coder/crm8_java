package exampleTest.chapter02;

import java.util.Scanner;

public class example08_01 {

    private static String gender;

		public static void main(String[] args) {

    	//주민번호를이용하여남자인지여자인지구분하여출력하세요.
    	//입력데이터예시)- 주민번호: 990819-2123456    	
    	
        // 1. 키보드로부터 입력받는다.ㅌ
        Scanner scan = new Scanner(System.in);

        System.out.print("주민번호를 입력하세요(- 포함) :");
        String strNum = scan.nextLine();

        // 2. 입력받은 문자열을 추출
        strNum.charAt(7);
       
        
        //3. 성별구분
        String gneder;

        if (strNum.charAt(8) == 1 ) {
            gender = "남자";
        } else {
        	  gender = "여자";
        }
       
               
        // 3. 출력
       
//        System.out.printf("나이 : %d \n",age);
        System.out.printf("%s \n", gender);
        

        // 4. 종료
        scan.close();
        System.out.println("The end!");
    }

    
}