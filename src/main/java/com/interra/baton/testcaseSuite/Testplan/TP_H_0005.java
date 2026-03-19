package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_H_0005 {




	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton exports all the selected test plans in downloads folder in zip format. ID: user");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("Edition", "NotStandard");
		attributeMap.put("TESTCASE_ID", "TP_H_0005");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_H_0005(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for TP_H_0005",
				1);
				
		/************* Select TestPlan. *******************/
		
		//this implemented in exportTP function
		//Testplan.accessTestplan().gotoTestplanPage();
		//Logging in with user id
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		
		/*************
		 * TP_H_0005
		 * Verify that Baton exports all the selected test plans in downloads folder in zip format with user ID
		 *******************/
		
		//Select test plans to export
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_LIST");
		WebElement elem = eleparser.getElementObj();
		Integer rowflag =1;
		Integer includerows =3;
		
		ArrayList<String> testplanlist = new ArrayList<>();
		//adding test plans in list to select and export
		testplanlist.add("AllFormatTestPlan");
		testplanlist.add("Global Test Plan");
		testplanlist.add("Global Test Plan With all check enable");
		//clearing folder 
		
		//String dlocation = "C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+File.separator+"Downloads"+File.separator+"TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		
		
		Browser.getBrowserInstance().delay(8);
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
			Browser.getBrowserInstance().delay(20);
		SuiteUtility.accessSuiteUtility().unzip(f.getAbsolutePath(), f.getParent());
		this.objBrowser.objTLM
		.addReport(" [ REPORT | Testcase ] : Unzipping done from:" + f.getAbsolutePath()+" to "+f.getParent() , 1);
		}		
		//verify files
		//final location where all files will be there
		//dlocation = dlocation+ "\\" + downloadname ;
		for(String fname : testplanlist)
		{
			File f = new File(downloadname + File.separator + fname + ".xml");
			System.out.println(f.getAbsolutePath());
			if (f.exists())
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported test plan: " + fname, 1, "EQ", 1, 1);
			else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification failed for exported test plan: " + fname, 1, "EQ", 0, 1);
		}
		
		
		
		//	"C:\\Users\\"+System.getProperty("user.name")+"\\Downloads\\TP_Exports"
		
		Browser.getBrowserInstance().delay(2);
		//Testplan.accessTestplan().OpenRelatedSettings();
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Deleting files in clean state actions for TP_H_0005 ", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		
		

	}

	

	
	

}
