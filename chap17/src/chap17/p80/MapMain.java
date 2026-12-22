package chap17.p80;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapMain {

	public static void main(String[] args) {
		
	// 1. 삽입 HashMap<K,V> 생성 추가 : [1,가나다], [2,나다라], [3,다라마]
			Map<Integer, String> map = new HashMap<Integer, String>();
			// map.put(new Integer(1), new String("가"));
			map.put(1, "가나다");
			map.put(2, "나다라");
			map.put(3, "다라마");
			System.out.printf("Map toString : %s \n", map.toString());

			// 2.다른 리스트를 현재 리스트 추가
			// {1=가나다, 2=나다라, 3=다라마} + {4=라마바, 5=마바사} =>{1=가나다, 2=나다라, 3=다라마, 4=라마바, 5=마바사}
			Map<Integer, String> map2 = new HashMap<Integer, String>();
			map2.put(4, "라마바");
			map2.put(5, "마바사");
			map.putAll(map2);
			System.out.printf("map.putAll(map2) : %s \n", map.toString());

			// 3 변경 {1=가나다, 2=나다라, 3=다라마, 4=라마바, 5=마바사} 2번째 2=나다라 -> 2=사자차
			map.replace(2, "사자차");
			System.out.printf("map.replace(2, 사자차) : %s \n", map.toString());

			// 4 변경 {1=가나다, 2=사자차, 3=다라마, 4=라마바, 5=마바사} 2번째 2=사자차 -> 2=자차아
			map.replace(3, "다라마", "자차아");
			System.out.printf("map.replace(3, 다라마, 자차아) : %s \n", map.toString());

			// 5.선택 내용을 가져온다. {1=가나다, 2=사자차, 3=자차아, 4=라마바, 5=마바사}  ->key 3을 가져와라.
			String value = map.get(3);
			System.out.printf("String value = map.get(3) : %s \n", value);

			// 6.선택 내용을 가져온다.(반복문을 모두가져와서 출력할것)
			//1) key => keySet으로 가져와서 Set으로 변경한다.
			Set<Integer> set = map.keySet();
			//2) 향상된 포문으로 값을 출력한다.
			for (Integer key : set) {
				String value2 = map.get(key);
				System.out.printf("{%d=%s} ",key,value2);
			}
			System.out.println();
			
			// 7. containsKey(K) 체크하는 함수, containsValue(V)
			//{1=가나다} {2=사자차} {3=자차아} {4=라마바} {5=마바사} key객체가 3 존재하는지, Value객체가 "아바사"
			 System.out.printf("map.containsKey(3): %b\n",map.containsKey(3));
			 System.out.printf("map.containsValue(마바사): %b\n",map.containsValue("마바사"));
			 
			//8. Map<Key,Value> => key객체를 keySet() 활용해서 Set으로 변경한다.
				Set<Integer> set2 = map.keySet();
				System.out.printf("Set<Integer> set2 = map.keySet(): %s \n", set2.toString());
				
			//9. Map<Key,Value> => key객체의 Value객체를 하나의 쌍으로 가져와서 
				Set<Map.Entry<Integer,String>> set3 = map.entrySet();
				System.out.printf("Set<Map.Entry<Integer,String>> set3 = map.entrySet(): %s \n", set3.toString());
				
			//10. 사이즈을 체크한다. 
				System.out.printf("map.size(): %d \n", map.size());
				
			//11.제거  [1=가나다, 2=사자차, 3=자차아, 4=라마바, 5=마바사] key객체 2를 제거한다.
				map.remove(2);
				System.out.printf("map.remove(2): %s \n", map.toString());
				
			//12.제거  [1=가나다, 3=자차아, 4=라마바, 5=마바사] key객체 2를 제거한다.
			map.remove(3,"자차아");
			System.out.printf("map.remove(3,자차아): %s \n", map.toString());
				
			//13. 전체제거
			map.clear();
			System.out.printf("map.clear(); %s \n", map.toString());
			
			//14. isEmpty()
			map.isEmpty();
			System.out.printf("map.isEmpty(); %b \n", map.toString());
			
			//15.Map<Key,Value> => keySet() => Set<Key> => toArray() => Object[] or Integer[]
			//1) keySet을 이용해서 Set으로 변경한다.
			map.put(1, "가나다");
			map.put(2, "나다라");
			map.put(3, "다라마");
			Set<Integer> set5 = map.keySet();
			//2) Set에서 toArray(new Integer[0] Integer[]배열로 변경한다.
			Integer[] intArray = set5.toArray(new Integer[0]);
			//3)배열로 출력
			System.out.printf("Arrays.toString(intArray) : %s \n",Arrays.toString(intArray));
			//4)키객체를 이용해서 Value값을 출력한다.
			for (int i = 0; i < intArray.length; i++) {
				Integer key = intArray[i];
				String value4 = map.get(key);
				System.out.printf("{%d=%s}",key,value4);
			}
			System.out.println();

			

			/*
			 

			 * // 13. 리스트를 배열로 만들고 배열내용을 출력한다. // [가, 나, 다] Object[] objArr = al.toArray();
			 * System.out.printf("Object[] objArr = al.toArray() : %s \n",
			 * Arrays.toString(objArr));
			 * 
			 * // 14. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[] 받는다. String[]
			 * strArr = al.toArray(new String[0]);
			 * System.out.printf("String[] str = al.toArray(new String[0]) : %s \n",
			 * Arrays.toString(strArr));
			 * 
			 * // 15. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[4] 받는다. String[]
			 * strArr2 = al.toArray(new String[4]);
			 * System.out.printf("String[] str = al.toArray(new String[4]) : %s \n",
			 * Arrays.toString(strArr2));
			 * 
			 * // 16. 배열을 리스트로 변경한다. String[] strArr3 = new String[]{"다", "라", "바"} => //
			 * list<String> // 조심(정적리스트): 삭제, 추가안됨, 수정됨 String[] strArr3 = new String[] {
			 * "다", "라", "바" }; List<String> al4 = Arrays.asList(strArr3);
			 * System.out.printf("List<String> al4 = Arrays.asList(strArr3) : %s \n",
			 * al4.toString());
			 * 
			 * // 17 배열을 리스트로 변경한다. String[] strArr4 = new String[]{"다", "라", "바"} => //
			 * list<String> // 조심(정적리스트): 삭제, 추가안됨, 수정됨 => 이 모든것을 다 되게 진행하고자 할때 String[]
			 * strArr4 = new String[] { "다", "라", "바" }; List<String> al5 = new
			 * ArrayList<String>(Arrays.asList(strArr4));
			 * System.out.printf("new ArrayList<String>(Arrays.asList(strArr4)) : %s \n",
			 * al5.toString()); al5.add("사"); al5.remove("다");
			 * System.out.printf("al5.add(사) al5.remove(다) : %s \n", al5.toString());
			 * 
			 * // 18 List내용중에 원하는 객체가 있는지 체크하는 함수 // contians(Object obj) // al5 [바, 라, 사]
			 * System.out.printf("al5[바, 라, 사] = al5.contains(바): %s \n",
			 * al5.contains("바"));
			 * System.out.printf("al5[바, 라, 사] = al5.contains(가): %s \n",
			 * al5.contains("가"));
			 */
	}

}
