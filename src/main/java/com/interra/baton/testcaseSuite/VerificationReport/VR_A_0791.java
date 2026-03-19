package com.interra.baton.testcaseSuite.VerificationReport;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0791 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that file should be aborted if FLAC license is not available");
	attributeMap.put("JIRA_ID", "BTN-37527");
	attributeMap.put("PRIORITY", "1");
	attributeMap.put("TESTCASE_ID", "VR_A_0791");
	attributeMap.put("SVN_REVISION","");	
}
public VR_A_0791 (Browser browser) {
	objBrowser = browser;
	initializeTestcase();
	objBrowser.objTLM.setAttributes(attributeMap);
	
}
	
	
/************************
 * Execute the Testcase 
 * @throws IOException 
 * Author:Garima
****************************/
		
public final void executeTestcase() throws IOException{
			
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0791",	1);
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Fetch license file and create copy with disable FLAC Feature : ",	1);	
	String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() 
			+ "//doc//interrad All Features.lic";
	String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "//doc//interrad_lic_testing_new.lic";
	ArrayList<String> lic_comment = new ArrayList<String>();
	lic_comment.add("BatonFLAC");
	SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Upload New License with disable BatonFLAC Feature  : ",	1);	
	try {
		SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(new_license);
	} catch (UnsupportedEncodingException e) {
		e.printStackTrace();
	}
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Check License Upload Successfully  : ",	1);		
	Navigator.navigateTo("License");
	LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();
	
	map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
	System.out.println("MAP2 ::::: " + map2);
	int flag = 0;
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Check BatonFLAC Feature disable  : ",	1);	
	for (String str : map2.keySet()) {
		if (str.contains("BatonFLAC")) {
			if (map2.get(str).contains("icon false")) {
				flag++;
			}
		}
	}
	TLM.accessTLM().addReport("License Feature BatonFLAC is Disable ",1,"EQ",flag, 1);
	
	this.objBrowser.objTLM.addReport(" [ Testcase | License ] Create Test Plan from Scratch  : ",	1);		
	Browser.getBrowserInstance().delay(3);
	TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
	TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
	TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
	DescriptionValues.put("Name:", "VR_A_0791");
	WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
	WorkflowstageAndDescription.put("Description", DescriptionValues);
	TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
	
	ArrayList<String> Arraylist3 = new ArrayList<String>();
	

	Arraylist3.add("Elementary Audio Formats");
	ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
	
	Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
	Browser.getBrowserInstance().delay(5);
	try{
		TestplanNew.accessTestplanNew().openTestplan("VR_A_0791");
		this.objBrowser.objTLM.addReport(" [ Testcase | License ] :Test Plan Open", 1, "EQ",1, 1);
	}
	catch(Exception e) {
		this.objBrowser.objTLM.addReport(" [ Testcase | License ]  :Test Plan Open", 1, "EQ",0, 1);
	}
	
	// actual path of File is : - \\192.168.4.86\VegaArea\VMA_Area\TestStreams\FLAC  : - Garima(Discussed with Ankit Gupta)
	String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
	String Path1 = Path + "\\BatonDump\\TestStreams\\FLAC\\116-288045-0017.flac";
	
	// To schedule a single stream.
	Object TaskReport = null;
	XmlRpcClient AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	Vector verifyFileParams = new Vector();
	verifyFileParams.addElement("VR_A_0791");
	verifyFileParams.addElement("");
	verifyFileParams.addElement("High");
	verifyFileParams.addElement(Path1);
	/*******************************************************************/
	try {
		TaskReport = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
	} catch (Exception e2) {
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
				1);
		return;
	}
	//Navigator.navigateTo("Profiles");
	Browser.getBrowserInstance().delay(10);
	Navigator.navigateTo("TASKS");
	/** To check if the file got aborted. **/
	flag = 0;
	outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
			ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
		if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("status_aborted")) {
			flag = 1;
			break outer;
		}
	}
	TLM.accessTLM().addReport(" File should be aborted with message “Aborted:"
			+ " LicenseError: Cannot find feature BatonFLAC in the license file”.", 1, "EQ", flag, 1);

}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0790",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_A_0791");
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		try {
			String Actual_License = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad.lic";
			SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(Actual_License);
			TLM.accessTLM().addReport(" [ Testcase | License] : Upload License ", 1, "EQ", 1, 1);
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		
				try {
					String dest = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad_lic_testing_new.lic";
					File file = new File(dest);
					if (file.delete()) {
						TLM.accessTLM().addReport(" [ Testcase | License] :Delete License File"+ file.getName(), 1, "EQ", 1, 1);
						
					} else {
						TLM.accessTLM().addReport(" [ Testcase | License] :Delete License File", 1, "EQ", 0, 1);
								}
					} catch (Exception e) {
						e.printStackTrace();
					}
			
	 }
	
	}
	
