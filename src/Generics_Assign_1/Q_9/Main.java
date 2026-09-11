package Generics_Assign_1.Q_9;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

/*
 *  create a HashMap.
store  prn no. and students name of 10 students inside the HashMap.
and display..
 */
public class Main {
	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "Name_1");
		map.put(2, "Name_2");
		map.put(3, "Name_3");
		map.put(4, "Name_4");
		map.put(5, "Name_5");
		map.put(6, "Name_6");
		map.put(7, "Name_7");
		map.put(8, "Name_8");
		map.put(9, "Name_9");
		map.put(10, "Name_10");
		map.put(11, "Name_11");
		
		for(Map.Entry<Integer, String> entry : map.entrySet()) {
			System.out.println(entry.getKey()+" "+ entry.getValue());
		}
		
	}
}
