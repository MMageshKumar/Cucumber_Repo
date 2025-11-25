package single.ton;

import local.resource.POMHelp;

public class PageObjectManager {  // it is collection of Singleton and POMHelp classes.
	// These class are not comes under cucumber

	
	private static PageObjectManager Mngr;
	
    private POMHelp fl;
	
	
	public static PageObjectManager getMngr()
	{
		return Mngr==null? Mngr=new PageObjectManager():Mngr;
	}
	
	
	public POMHelp getFl() 
	{
		return fl==null?fl=new POMHelp():fl;
	}

	
	
	

 public static void main (String[] args) {
	 
	 Mngr.getMngr();
	POMHelp mani = Mngr.getFl();
	System.out.println(mani.getPassword());
	 
 }}