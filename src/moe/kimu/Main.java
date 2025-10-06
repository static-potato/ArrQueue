package moe.kimu;

import java.util.PriorityQueue;
import java.util.Queue;

public class Main {
	public static void main(String[] args) {
		Queue<Integer> myQueue = new PriorityQueue<>();
		ArrQueue<Integer> myArrQueue = new ArrQueue<>();
		
		myQueue.add(10);
		myQueue.add(20);
		myQueue.add(30);

		myArrQueue.add(10);
		myArrQueue.add(20);
		myArrQueue.add(30);
		
		System.out.println("Poll @ Queue: " + myQueue.poll());
		System.out.println("Poll @ ArrQueue: " + myArrQueue.poll());
		
		System.out.println("Peek @ Queue: " + myQueue.peek());
		System.out.println("Peek @ ArrQueue: " + myArrQueue.peek());
		
		System.out.println("Size @ Queue: " + myQueue.size());
		System.out.println("Size @ ArrQueue: " + myArrQueue.size());

		System.out.println("isEmpty @ Queue: " + myQueue.isEmpty());
		System.out.println("isEmpty @ ArrQueue: " + myArrQueue.isEmpty());
		
		System.out.println("toString @ Queue: " + myQueue.toString());
		System.out.println("toString @ ArrQueue: " + myArrQueue.toString());
		
		myQueue.clear();
		myArrQueue.clear();
	}
}
