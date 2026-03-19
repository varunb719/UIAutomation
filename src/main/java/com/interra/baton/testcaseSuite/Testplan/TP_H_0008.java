package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_H_0008 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton allows to  export all the selected test plans with unicode characters in downloads folder in zip");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_H_0008");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_H_0008(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {

		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for TP_H_0008",
				1);
				
		/************* Create TestPlan. *******************/
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();

		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");

		DescriptionValues.put("Name:", "뮻호뮻호");
		DescriptionValues.put("Summary:", "Test Plan From Scratch With Unicode");
		DescriptionValues.put("Description:", "Test Plan Description");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Containers");
		ElementeryFormats.put("Containers", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);
		Browser.getBrowserInstance().delay(5);
		
		//this implemented in exportTP function
		//Testplan.accessTestplan().gotoTestplanPage();
		
		/*************
		 * TP_H_0008
		 * Verify that Baton exports all the selected test plans with unicode in downloads folder 
		 *******************/
		
		//Select test plans to export
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_LIST");
		WebElement elem = eleparser.getElementObj();
		Integer rowflag =1;
		Integer includerows =3;
		
	
		
		ArrayList<String> testplanlist = new ArrayList<>();
		//adding test plans in list to select and export
		testplanlist.add("뮻호뮻호");
		//clearing folder 
		
		//String dlocation = "C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+File.separator+"Downloads"+File.separator+"TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();

		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		
		
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		
		//exports files in the specific folder
		Testplan.accessTestplan().exportTestPlan(testplanlist);
		Browser.getBrowserInstance().delay(20);
		String downloadname = "";
		//fetch name downloaded file and calls extraction on it
		File dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getAbsolutePath().replaceFirst("[.][^.]+$", "");
		
		//unzipped	
		SuiteUtility.accessSuiteUtility().unzip(f.getAbsolutePath(), f.getParent());
		this.objBrowser.objTLM
		.addReport(" [ REPORT | Testcase ] : Unzipping done from:" + f.getAbsolutePath()+" to "+f.getParent() , 1);
		}		
		for(String fname : testplanlist)
		{
			File f = new File(downloadname + File.separator + fname + ".xml");
			System.out.println(f.getAbsolutePath());
			if (f.exists())
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported test plan: " + fname, 1, "EQ", 1, 1);
			else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification failed for exported test plan: " + fname, 1, "EQ", 0, 1);
		}
		
	

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Deleting files and unicode test plan = in clean state actions for TP_H_0008 ", 1);
	
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		
		//Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch0049");

		// Delete Task
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	

	
	

}
