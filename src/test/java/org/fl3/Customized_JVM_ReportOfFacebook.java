package org.fl3;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Customized_JVM_ReportOfFacebook // First of all this Class needs Cucumber Reporting dependency.
{
// this class root cause of work only our Pre  defined json file.
	
	public static void jvmRipGenMethod (String Location, String json)
	{
//	    step 1
		File one=new File(Location);

//		step 2
		Configuration two=new Configuration(one, "Face book");
		two.addClassifications("windows", "10 pro");
		two.addClassifications("eclipse", "proton");
		two.addClassifications("laptop", "14 inch");
		
//		step 3 Here give  available name input json, jsonFiles fixed and Parameter String = original json file.
		List <String> jsonFiles=new LinkedList <String> () ;
		jsonFiles.add(json);
		
		ReportBuilder four=new ReportBuilder(jsonFiles, two);
		four.generateReports();
	}
}
