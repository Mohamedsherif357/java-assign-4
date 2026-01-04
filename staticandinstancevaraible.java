package oopsprogram;

public class staticandinstancevaraible {
	static int a=49; //static variable
	
	int x=30;// instance variable
	int y=68;
	int z =34;
	void show()  
	{  
		System.out.println("value x ="+x);
		System.out.println("value y="+y);
		System.out.println("value z="+z);
		
	}
	public static void main(String[] args) {
		// staticandinstancevaraible.a=90; declaration
		
		System.out.println("static variable:"+staticandinstancevaraible.a);
		
		staticandinstancevaraible obj =new staticandinstancevaraible();
		obj.show();
	
	}
} 

