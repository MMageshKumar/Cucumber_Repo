package org.stepDefinition1;

import cucumber.api.java.*;

public class Hooks {
	
	@Before (order=1,value="@smoke")
	public void beforechecking1 () {
		 
		System.out.println("------------Before 1-------------- ");
	}
	
	@Before (order=2, value="@smoke")
	public void beforechecking2 () {
		 
		System.out.println("------------Before 2-------------- ");
	}

	@After (order=2, value="@smoke")
	public void Afterchecking1 () {
		 
		System.out.println("------------After 1-------------- ");
	}
	
	@After (order=1, value="@smoke")
	public void Afterchecking2 () {
		 
		System.out.println("------------After 2-------------- ");
	}
}
