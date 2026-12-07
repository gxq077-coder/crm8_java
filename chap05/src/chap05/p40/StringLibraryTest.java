package chap05.p40;

public class StringLibraryTest {

	public static void main(String[] args) {
		// 1.string메소드에서 length():문자열길이
		String str1 = new String("Hello java!");
		System.out.printf("new String(\"Hello java!\") 문자열길이 = %d \n", str1.length());
		
		// 2.charAt(위치):해당되는 위치의 값을 문자로 반환
		String str2 = new String("Hello java!");
		char charData= str2.charAt(0);
		System.out.printf("str2.charAt(0); = %c \n", charData);

		// 3.indexOf('j'):해당되는 위치값을 정수형으로 리턴
		String str3 = new String("Hello java!");
		int index= str3.indexOf("a");
		System.out.printf("str3.indexOf(\"java\") = %d \n", index);
		
		// 4.lastIndexOf('a'):해당되는 위치값을 뒤에서 부터 찾아서 정수형으로 리턴
		String str4 = new String("Hello java!");
		int index2= str4.lastIndexOf("a");
		System.out.printf("str4.indexOf(\"java\") = %d \n", index2);
		
		// 5.String.valueOf(3.4)=>"3.4": 문자형타입으로 변경해서 문자형으로 리턴
		String str5 = String.valueOf(3.4);
				System.out.printf("String.valueOf(3.4) = %s \n", str5);
					
		// 6.concat(String str): 문자형타입으로 변경해서 문자형으로 리턴
				String str6 = new String("abc");
				String str7 = new String("def");
				String str8 = str6.concat(str7);
				System.out.printf("str6.concat(str7) = %s \n", str8);
		
		//7.String.valueOf(3.4)=>"3.4": 문자형타입으로 변경해서 문자형으로 리턴
				String str9 = new String("Hello java!");
				byte[] byteArray = str9.getBytes();
				for (int i = 0; i < byteArray.length; i++) {
									System.out.printf("%5d", byteArray[i]);
				}

				// 8. toCharArray(): 문자열을 char[]로 변환하시오.
				String str10 = new String("Hello java!");
				char[] charArray = str10.toCharArray();
				System.out.println();
				for (int i = 0; i < charArray.length; i++) {
					System.out.printf("%5c", charArray[i]);
				}
				
				// 9. toLowerCase(),toUpperCase(): 문자열을 모두 소문자, 대문자로 변환하시오.
				String str11 = new String("Hello java!");
				System.out.println();
				System.out.printf("소문자 %s \n",str11.toLowerCase());
				System.out.printf("대문자 %s \n",str11.toUpperCase());
				
				// 10.  replace(char oldChar, char newChar): 문자열대체
				String str12 = new String("Hello java!");
				String str13 = str12.replace("java", "html");
				System.out.printf("str12.replace(\"java\", \"html\") = %s \n",str13);
			
				// 11.   substring: 문자열을 시작위치와 끝위치까지 잘라서 문자열로 리턴한다.
				String str14 = new String("Hello java!");
				String str15 = str14.substring(6, 10);
				System.out.printf("str14.replace(6, 10) = %s \n",str15);
				
				// 12.   split(String regex): 문자열을 구분자로 분리해서 문자열 배열로 만든다.
				String str16 = new String("Great work today!");
				String[] strArray = str16.split(" ");
				for (int i = 0; i < strArray.length; i++) {
					System.out.printf("strArray[%d] = %s \n",i,strArray[i]);
				}
				// 13. trim(String): 문자열의 앞뒤 공백 제거
				String str17 = new String("         Hello java!       ");
				System.out.printf("**%s**\n",str17);
				System.out.printf("**%s**\n",str17.trim());
				
				// 14. 객체(문자열)비교는 ==이것으로 안된다. 무조건 다른방법(함수)으로 해야된다.
				String str18 = new String("java");
				String str19 = new String("java");
				String str20 = "java";
				String str21 = "java";
				
				System.out.printf("str18 = str19 결과 %b \n",str18 == str19);
				System.out.printf("str20 = str21 결과 %b \n",str20 == str21);
				System.out.printf("str18.equals(str19) 결과 %b \n",str18.equals(str19));
				System.out.printf("str20.equals(str21) 결과 %b \n",str20.equals(str21));
				System.out.printf("str18.equals(str20) 결과 %b \n",str18.equals(str20));
				
				// 15. equalsIgnoreCase : 서로다른 문자열을 대소문자로 상관없이 비교하는 방법
				String str22 = new String("JAVA");
				String str23 = new String("java");
				System.out.printf("str22.equals(str23) 결과 %b \n",str22.equals(str23));
				System.out.printf("str22. equalsIgnoreCase(str23) 결과 %b \n",str22. equalsIgnoreCase(str23));
				
				
	}

}
