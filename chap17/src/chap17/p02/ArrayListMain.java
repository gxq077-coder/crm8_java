package chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain {

	public static void main(String[] args) {
		// List (ArrayList, LinkedList, Vector)
		ArrayList<String> al = new ArrayList<String>();
		//1.삽입
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("list size = %d \n", al.size());
		System.out.printf("list toString = %s \n", al.toString());
		
		//2.제거
		al.remove("다");
		al.remove("마");
		System.out.printf("list size = %d \n", al.size());
		System.out.printf("al.remove(다)(마)= %s \n", al.toString());
		
		
		//3.추가 [가, 나, 라, 바, 사] "라"위치에 "차"를 추가.
		al.add(2,"차");
		System.out.printf("al.add(2,차)list toString = %s \n", al.toString());
		
		//4.다른 리스트를 현재 리스트에 추가
		//[가, 나, 차, 라, 바, 사]+[카, 타] = [가, 나, 차, 라, 바, 사, 카, 타]
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("al.addAll(al2)list toString = %s \n", al.toString());
		
		//5.다른 리스트를 현재 리스트의 2번째 위치(나)에 추가 
		//[가, 나, 차, 라, 바, 사, 카, 타] + [파, 하] => [가, 파, 하, 나, 차, 라, 바, 사, 카, 타]
		ArrayList<String> al3 = new ArrayList<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(1, al3);
		System.out.printf("al.addAll(1,al3)list toString = %s \n", al.toString());
		
		//6.변경 [가, 파, 하, 나, 차, 라, 바, 사, 카, 타] 2번째 파 -> 아 변경
		al.set(1, "아");
		System.out.printf("al.set(1,아);list toString = %s \n", al.toString());
		
		//7.삭제 [가, 아, 하, 나, 차, 라, 바, 사, 카, 타] 아 삭제 (idex를 이용)
		al.remove(1);
		System.out.printf("al.remove(1);list toString = %s \n", al.toString());
		
		//8.삭제 [가, 하, 나, 차, 라, 바, 사, 카, 타]  카 삭제, (object를 이용)
		al.remove("카");
		System.out.printf("al.remove(카);list toString = %s \n", al.toString());
		
		//9.모두삭제 
		al.clear();
		System.out.printf("al.clear(); %s \n", al.toString());
		
		//10.내용이 하나도 없나요?
		System.out.printf("al.isEmpty(); %b \n", al.isEmpty());
		
		//11.현재 사이즈 체크한다.
		System.out.printf("al.size(); %d \n", al.size());
		
		//12. 가,나,다 추가하고, 내용을 반복문으로 출력한다.
		al.add("가");
		al.add("나");
		al.add("다");
		for (int i = 0; i < al.size(); i++) {
			System.out.printf("%-4s", al.get(i));
		}
		System.out.println();
		
		//13. 리스트를 배열로 만들고 배열내용을 출력한다.
		Object[] objarr = al.toArray();
		System.out.printf("Object[] objarr = al.toArray() : %s \n", Arrays.toString(objarr));
		
		//14. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[]로 받는다.
		String[] strArr = al.toArray(new String[0]);
		System.out.printf("String[] strArr = al.toArray(new String[0]) : %s \n", Arrays.toString(strArr));
		
		//15. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[]로 받는다.
		String[] strArr2 = al.toArray(new String[4]);
		System.out.printf("String[] strArr = al.toArray(new String[4]) : %s \n", Arrays.toString(strArr2));
		
		//16. 배열을 리스트로 변경한다. String[] strArr3 = new String[ ]{"다","라","바"}; => list<String>
		//조심(정적리스트): 삭제/추가안됨, 수정됨.
		 String[] strArr3 = new String[]{"다","라","바"};
		 List<String> al4 = Arrays.asList(strArr3);
		 System.out.printf("List<String> a14List = Arrays.asList(strArr3): %s \n", al4.toString());
		 al4.set(0, "가");
		 System.out.printf(" al4.set(0, \"가\"): %s \n", al4.toString());
		
		 //17. 배열을 리스트로 변경한다. String[] strArr3 = new String[ ]{"다","라","바"}; => list<String>
		 //조심(정적리스트): 삭제/추가안됨, 수정됨. => 다되게 하고싶을때
		 String[] strArr4 = new String[]{"다","라","바"};
		 ArrayList<String> al5 = new ArrayList<String>(Arrays.asList(strArr4));
		 System.out.printf("new ArrayList<String>(Arrays.asList(strArr4)); %s \n", al5.toString());
		 al5.add("사");
		 al5.remove("다");
		 System.out.printf("al5.add(사) al5.remove(다) ; %s \n", al5.toString());
	}

}























































