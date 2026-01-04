package oopsprogram;

public class local_instance_static_variable {
	static int m=90; //static variable
	void show() {
		int x=50;
		int y=60;
		int a=78;
	 System.out.println( "local variable:"+a);
	 
	 System.out.println("instance variable="+x);
	 System.out.println("instance variable="+y);
	 

	}
	

	public static void main(String[] args) {
		 local_instance_static_variable L1 =new  local_instance_static_variable();
		 System.out.println("static varaible="+local_instance_static_variable.m);
				 L1.show();
		 
		
			
			
			 
			
		
	

	}

}
