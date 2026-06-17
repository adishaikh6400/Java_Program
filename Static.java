class Main{
	public static void main(String args[]){
		
		staticDemo s1 = new staticDemo(1,"Adi",1000);
		s1.details();
		staticDemo s2 = new staticDemo(2,"Fin",1000);
		s2.details();
		staticDemo s3 = new staticDemo(3,"John",1000);
		s3.details();
		staticDemo s4 = new staticDemo(4,"Veer",1000);
		s4.details();
		System.out.println("The Number of Object is: "+ staticDemo.count);
		
	}
}

class staticDemo{
	private int id;
	private String name;
	private int sal;
	static int count;
	
	staticDemo(int id, String name, int sal){
		this.id = id;
		this.name = name;
		this.sal = sal;
		count++;
	}
	
	public int getId(){
		return id;
	}
	
	public String getName(){
		return name;
	}
	
	public int getSal(){
		return sal;
	}
	
	public void setId(int id){
		this.id = id;
	}
	
	public void setName(String name){
		this.name= name;
	}
	
	public void setSal(int sal){
		this.sal = sal;
	}
	
	public void details(){
		System.out.println(this.id+ " " + this.name + " " + this.sal);
	}
}