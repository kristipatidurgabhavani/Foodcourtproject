package week1week2;

//public class stack 
//{
	import java.util.Stack; 
	import java.util.Scanner; 
	 public class stack
	{
	     public static void main(String[] args) 
	     {         
	        Stack<Integer> stack = new Stack<>(); 
	        Scanner sc = new Scanner(System.in); 
	         while (true) 
	         { 
	  System.out.println("\nChoose an option:"); 
	   System.out.println("1: Push an element onto the stack"); 
	  System.out.println("2: Pop an element from the stack"); 
	 System.out.println("3: Peek at the top element"); 
	 System.out.println("4: Check if the stack is empty"); 
	 System.out.println("5: Display the stack");            
	 System.out.println("6: Exit"); 
	int choice = sc.nextInt();             
	switch (choice) 
	{                 
	case 1: 
	System.out.print("Enter an integer to push onto the stack: "); 
	int element = sc.nextInt();                     
	stack.push(element); 
	System.out.println("Pushed " + element);                    
	break;                 
	case 2: 
	  if (!stack.isEmpty()) 
	{                         
	int poppedElement = stack.pop(); 
	System.out.println("Popped " + poppedElement); 
	 } 
	else 
	{ 
	System.out.println("The stack is empty. Nothing to pop.");                     }                     
	break;                 
	case 3: 
	if (!stack.isEmpty()) 
	{                         
	int topElement = stack.peek(); 
	System.out.println("Top element is " + topElement); 
	                   
	 } 
	else 
	{ 
	System.out.println("The stack is empty."); 
	 }                     
	break;                 
	case 4: 
	  if (stack.isEmpty()) 
	{ 
	  System.out.println("The stack is empty."); 
	  } 
	else 
	{ 
	 System.out.println("The stack is not empty.");                     
	 }                    
	 break; 
	case 5: 
	System.out.println("Stack contents: " + stack);                     
	break;                 
	case 6: 
	System.out.println("Exiting program.");                     
	sc.close();                     
	return;                 
	default: 
	System.out.println("Invalid choice. Please choose a valid option."); 
	            } 
	        } 
	    } 
	} 


