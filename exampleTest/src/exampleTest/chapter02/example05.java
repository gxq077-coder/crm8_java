package exampleTest.chapter02;

import java.util.Scanner;

public class example05 {

    public static void main(String[] args) {

        // 1. 키보드로부터 입력받는다.
        Scanner scan = new Scanner(System.in);

        System.out.print("- 이름:");
        String strName = scan.nextLine();

        System.out.print("- 학년:");
        String strGrade = scan.nextLine();

        System.out.print("- 반:");
        String strBan = scan.nextLine();

        System.out.print("- 번호:");
        String strId = scan.nextLine();

        System.out.print("- 성별:");
        String strGender = scan.nextLine();

        System.out.print("- 성적:");
        String strScore = scan.nextLine();

        // 2. 입력받은 문자열을 숫자로 변환
        int grade = Integer.parseInt(strGrade);
        int ban = Integer.parseInt(strBan);
        int id = Integer.parseInt(strId);
        double score = Double.parseDouble(strScore);

        // 3. 성별 판단
        String gender;

        if ("M".equals(strGender)) {
            gender = "남";
        } else {
            gender = "여";
        }

        // 4. 출력
        System.out.printf("이름 : %s \n", strName);
        System.out.printf("학년 : %d \n", grade);
        System.out.printf("반 : %d \n", ban);
        System.out.printf("번호 : %d \n", id);
        System.out.printf("성별 : %s \n", gender);
        System.out.printf("성적 : %.2f \n", score);

        System.out.printf(
            "%d학년 %d반 %d번 %s %s학생 성적은 %.2f이다. \n",
            grade, ban, id, strName, gender, score
        );

        // 5. 종료
        scan.close();
        System.out.println("The end!");
    }
}