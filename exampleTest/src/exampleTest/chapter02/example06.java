package exampleTest.chapter02;

import java.util.Scanner;

public class example06 {

    public static void main(String[] args) {

        // 1. 키보드로부터 입력받는다.
        Scanner scan = new Scanner(System.in);

        System.out.print("나이:");
        String strAge = scan.nextLine();

        // 2. 입력받은 문자열을 숫자로 변환
        int age = Integer.parseInt(strAge);
        
        //3. 나이구분
        String age1;

        if (age > 19) {
            age1 = "성인";
        } else if (age >= 13 && age <= 19) {
            age1 = "청소년";
        } else {
            age1 = "어린이";
        }
       
               
        // 3. 출력
       
//        System.out.printf("나이 : %d \n",age);
        System.out.printf("%s \n",age1);
        

        // 4. 종료
        scan.close();
        System.out.println("The end!");
    }

    
}