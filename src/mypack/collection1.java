package mypack;

import java.util.*;

public class collection1 {
	
	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<Integer> ();
		list.add(1);
		list.add(5);
		list.add(4);
		list.add(9);
		
		Collections.sort(list,Collections.reverseOrder());
	
		for(Integer i:list)
		{
			System.out.println(i);
			
		}
		
		
		
	}
}
