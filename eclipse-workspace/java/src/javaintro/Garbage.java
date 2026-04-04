package javaintro;

public class Garbage {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Garbage collected");
	}

	public static void main(String[] args) {
		
		//1.nullifying reference
		Garbage g1 = new Garbage();
		g1=null;
		
		// 2.reassigning reference
		Garbage g2 = new Garbage();
		Garbage g3 = g2; 
	    
		System.out.println("g3");
		
		//3.anonymous reference
		new Garbage();
		System.out.println("g1");
		System.out.println("g2");
		System.gc();
		
		
	  

	}

}
