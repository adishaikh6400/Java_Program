class Example{
	
	int a = 10;
	int b = 20;
	static int c = 30;
	static int d = 40;
	
	public static void main(String main[]){
		Example ex = new Example();
		Example ex2 = new Example();
		
		System.out.println(ex.a);
		System.out.println(ex.b);
		System.out.println(ex.c);
		System.out.println(ex.d);
		
		ex2.a = 100;
		ex2.b = 200;
		ex2.c = 300;
		ex2.d = 400;
		
		System.out.println(ex2.a);
		System.out.println(ex2.b);
		System.out.println(ex2.c);
		System.out.println(ex2.d);
		
		
	}
	
	
}
