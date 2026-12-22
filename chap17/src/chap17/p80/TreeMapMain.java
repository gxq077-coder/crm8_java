package chap17.p80;

import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.TreeMap;

import chap17.p47.Student;

public class TreeMapMain {

	public static void main(String[] args) {

	// 1.add() 삽입 TreeSet 생성 추가 삽입할때 Comparable<Student>
		TreeMap<Student,Integer> tm = new TreeMap<Student,Integer>();
			for (int i = 0; i < 50; i++) {
				int index = (int) (Math.random() * (99 - 1 + 1) + 1);
				tm.put(new Student(index, "길동"+i), (int)(Math.random()*(100 - 20 +1) + 20));
			}
			System.out.printf("TreeMap.toString():%s\n", tm.toString());
			System.out.printf("TreeMap.toString():%s\n", tm.size());
			
			
		

			// 2.first() 정렬에서 가장처음객체 리턴
			System.out.printf("tm.firstKey():%s\n", tm.firstKey());

			// 3.last() 정렬에서 가장마지막객체 리턴
			System.out.printf("tm.lastKey():%s\n", tm.lastKey());

			// 4.lower(E) 정렬에서 E객체 가장가까운 작은객체 리턴
			System.out.printf("tm.lowerKey(new Student(50, 길동)):\n%s\n", tm.lowerKey(new Student(50, "길동")));

			// 5.higher(E) 정렬에서 E객체 가장가까운 큰객체 리턴
			System.out.printf("tm.higherKey(new Student(50, 길동)):\n%s\n", tm.higherKey(new Student(50, "길동")));

			// 6.floor(E) 정렬에서 E객체 가장가까운것에서 같거나 작은객체 리턴
			System.out.printf("tm.floorKey(new Student(50, 길동)):\n%s\n", tm.floorKey(new Student(50, "길동")));

			// 7.ceiling(E) 정렬에서 E객체 가장가까운것에서 같거나 큰객체 리턴
			System.out.printf("tm.ceilingKey(new Student(50, 길동)):\n%s\n", tm.ceilingKey(new Student(50, "길동")));

			// 8. pollFirst(): 정렬에서 가장처음객체를 빼서 가져온다.
			System.out.printf("TreeMap size = %d\n", tm.size());
			Map.Entry<Student,Integer> entry = tm.pollFirstEntry();
			System.out.printf("ts.pollFirsKey():%s\n", entry);
			System.out.printf("TreeMap size = %d\n", tm.size());

			// 9. pollLast(): 정렬에서 가장마지막객체를 빼서 가져온다.
			System.out.printf("TreeSet size = %d\n", tm.size());
			Map.Entry<Student,Integer> entry2 = tm.pollLastEntry();
			System.out.printf("ts.pollLast():%s\n", entry2);
			System.out.printf("TreeSet size = %d\n", tm.size());

			// 10.headMap(E:큰값객체): 정렬에서 E객체중심으로 처음부터 ~ E객체 이전까지 해당되는 객체 모두리턴
			// 작은값<= x < 큰값
			SortedMap<Student,Integer> sortMap = tm.headMap(new Student(50, "길동"));
			System.out.printf("tm.headSet(new Student(50,길동)):\n%s\n", sortMap.toString());

			// 11.headMap(E:큰값객체): 정렬에서 E객체중심으로 처음부터 ~ E객체 이전까지 해당되는 객체 모두리턴
			// 작은값<= x < 큰값
			SortedMap<Student,Integer> sortMap2 = tm.headMap(new Student(50, "길동"),true);
			System.out.printf("tm.headSet(new Student(50,길동)):\n%s\n", sortMap2.toString());
			

			// 12.tailMap(E:작은값객체): 정렬에서 E객체중심으로 E객체부터 ~ 마지막까지 이전까지 해당되는 객체 모두리턴
			// 작은값<= x < 큰값
			SortedMap<Student,Integer> tailMap = tm.tailMap(new Student(50, "길동"));
			System.out.printf("tm.tailSet(new Student(50,길동)):%s\n", tailMap.toString());
			
			// 12.tailMap(E:작은값객체): 정렬에서 E객체중심으로 E객체부터 ~ 마지막까지 이전까지 해당되는 객체 모두리턴
			// 작은값<= x < 큰값
			SortedMap<Student,Integer> tailMap2 = tm.tailMap(new Student(50, "길동"),false);
			System.out.printf("tm.tailSet(new Student(50,길동)):%s\n", tailMap2.toString());
			
			
			// 14.SortedMap<E> =  subMap(E fromElement, E toElement)
			//from <= X < to
			SortedMap<Student,Integer> subMap = tm.subMap(new Student(10,"길동"), new Student(50,"길동"));
			System.out.printf("ts.subMap(new Student(10,길동), new Student(50,길동)):\n%s\n", subMap.toString());
			
			// 15.SortedMap<E> =  subMap(E fromElement, E toElement, boolean)
			//from <= X <= to
			SortedMap<Student,Integer> subMap2 = tm.subMap(new Student(10,"길동"),true, new Student(50,"길동"),true);
			System.out.printf("ts.subMap2(new Student(10,길동), new Student(50,길동)):\n%s\n", subMap2.toString());
			
			
			// 16. NavigableSet<Student> descendingSet = tm.descendingSet()
			// 현재 정렬된것을 반대로 정렬(내림차순 -> 오름차순 , 오름차순 - 내림차순)
			NavigableSet<Student> descendingKeySet = tm.descendingKeySet();
			System.out.printf("ts.descendingSet():\n%s\n", tm.descendingKeySet());
			
			// 16. NavigableMap<Student,Integer> descendingMap = tm.descendingSet()
			// 현재 정렬된것을 반대로 정렬(내림차순 -> 오름차순 , 오름차순 - 내림차순)
			NavigableMap<Student,Integer> descendingKeyMap = tm.descendingMap();
			System.out.printf("tm.descendingMap():\n%s\n", tm.descendingMap());
	}

}
