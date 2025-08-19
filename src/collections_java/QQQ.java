package collections_java;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class QQQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		PriorityQueue<Customer> q = new PriorityQueue<Customer>();
		
		q.add(new Customer(6,100,"gvs"));
		q.add(new Customer(2,800,"aks"));
		q.add(new Customer(4,200,"pks"));
		q.add(new Customer(5,700,"cks"));
		
		
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q);
		
		
		/*
		q.add(28);
		q.add(12);
		q.add(3);
		q.add(89);
		q.add(64);
		q.add(31);
		q.add(19);
		q.add(55);
		q.add(49);
		*/
		//Comparator.reverseOrder()
		
		//System.out.println(q);
		
		/*
		System.out.println("pool - " + q.poll());
		System.out.println(q);
		
		System.out.println("pool - " + q.poll());
		System.out.println(q);
		
		System.out.println("pool - " + q.poll());
		System.out.println(q);
		
		System.out.println("pool - " + q.poll());
		System.out.println(q);
		
		System.out.println("pool - " + q.poll());
		System.out.println(q);
		
		System.out.println("pool - " + q.poll());
		System.out.println(q);
		*/
		/*
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		q.remove();
		System.out.println(q);
		
		*/
	}

}
