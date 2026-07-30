package com.tnsif.collectoinFramework;

import java.util.Stack;

public class Stack1 {
public static void main(String[] args) {
	Stack<String> s=new Stack<>();
	s.push("java");
	s.push("python");
	s.push("react");
	s.push("python");
	
	System.out.println(s);
	//peek()
	System.out.println("top book" + s.peek());
	
	//serach()
			System.out.println(s.search("java"));
			
			//pop()
			System.out.println(s.pop());
			
			System.out.println(s);
			
			System.out.println(s.size());
			
		}

	}

