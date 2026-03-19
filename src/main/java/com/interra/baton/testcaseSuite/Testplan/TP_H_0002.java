package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_H_0002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton exports all the selected test plans in downloads folder in zip format.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_H_0002, TP_H_0010");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_H_0002(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_H_0002, TP_H_0009, TP_H_0010",1);
		/*************
		 * TP_H_0002 
		 * Verify that Baton exports all the selected test plans in downloads folder in zip format.
		 *TP_H_0009
		 *verifies theat data test plan can be exported succesfully
		 *TP_H_0010
		 *Verifies multiple test plans can be exp[orted succesfully
		 *******************/
		//clearing folder 
		//String dlocation = "C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+ File.separator +"Downloads"+File.separator+"TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		//Select test plans to export
		flag = 0;
		ArrayList<String> testplanlist = new ArrayList<>();
		//adding test plans in list to select and export
		testplanlist.add("AllFormatTestPlan");
		testplanlist.add("Global Test Plan");
		testplanlist.add("Global Test Plan With all check enable");
		testplanlist.add("Data Test Plan");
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
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Unzipping done from:" + f.getAbsolutePath()+" to "+f.getParent(),1);
		}		
		//verify files
		//final location where all files will be there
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
				.addReport(" [ MESS | cleanState ] : Deleting files in clean state actions for TP_H_0002, TP_H_0009, TP_H_0010 ", 1);
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	}

	

	
	

}
