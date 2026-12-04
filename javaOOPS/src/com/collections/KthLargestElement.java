package com.collections;

import java.util.PriorityQueue;

public class KthLargestElement {

	public static void main(String[] args) {
	int []arr= {5,2,6,8,9};
	int k=3;
	PriorityQueue pq=new PriorityQueue();
	for(int n:arr) {
		pq.add(n);
		if(pq.size()>k) {
			pq.poll();
		}
	}
	
	System.out.println(pq.peek());
	}

}
