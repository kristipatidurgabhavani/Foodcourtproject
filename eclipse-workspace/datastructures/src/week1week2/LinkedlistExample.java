package week1week2;
import java.util.LinkedList; 
public class LinkedlistExample 
{     
public static void main(String[] args) 
{ 
    LinkedList<Integer> numbers = new LinkedList<>(); 
    numbers.add(10);            
    numbers.add(20);        
    numbers.add(30);            
    numbers.add(40); 
  System.out.println("Initial LinkedList: " + numbers); 
  System.out.println("Element at index 2: " + numbers.get(2)); 
  numbers.addFirst(5); 
  System.out.println("After addFirst(5): " + numbers); 
  numbers.addLast(50); 
  System.out.println("After addLast(50): " + numbers);      
  numbers.removeFirst(); 
  System.out.println("After removeFirst(): " + numbers); 
  numbers.removeLast();         
  System.out.println("After removeLast(): " + numbers); 
  if (numbers.contains(20)) 
  { 
              System.out.println("The list contains 20"); 
   } 
  System.out.println("Iterating through LinkedList:");         
  for (int number : numbers) 
  { 
      System.out.println(number); 
   } 
  numbers.clear(); 
  System.out.println("After clearing the LinkedList: " + numbers); 
} 
} 

