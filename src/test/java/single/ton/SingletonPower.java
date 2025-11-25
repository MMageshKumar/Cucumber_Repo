package single.ton;

public class SingletonPower {
	// These classes are not comes under cucumber
	public static SingletonPower jacky;
	
	
	
	 private SingletonPower() {

	}
	
	
	// "getinstance" just our consideration mathod name only---Don't confuse
	public static SingletonPower getinstance ()
	{
		if (jacky==null) {
			
		jacky=new SingletonPower () ;
		
		System.out.println(" New Object Created ");
		
		}else {
		System.out.println(" Already Object Created ");
		}
		
		return jacky;
	}
	
	

	public static void main(String[] args) {
		
//		(SingletonPower)variable.getinstance();
		
		jacky.getinstance();
		
		System.out.println("------------------");
		
		jacky.getinstance();


	}

}
