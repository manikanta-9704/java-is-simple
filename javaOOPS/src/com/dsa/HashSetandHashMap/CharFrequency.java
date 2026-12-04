package com.dsa.HashSetandHashMap;

import java.util.ArrayList;
import java.util.HashMap;

public class CharFrequency {

	public static void main(String[] args) {
		String s="hello";
		//initially store frequency of each charecter in key value paires in map
		HashMap<Character,Integer> map=new HashMap<>();
		for(char ch:s.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		//store in arraylist to sort in frequency order
		ArrayList<Character> li=new ArrayList<>(map.keySet());
		li.sort((a,b)->map.get(b)-map.get(a));
		System.out.println(li);
		StringBuilder result=new StringBuilder();
		for(char ch:li) {
			int freq=map.get(ch);
			for(int i=0;i<freq;i++) {
				result.append(ch);
			}
		}
		System.out.println(result);

	}

}
