package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_G_0037 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that EBU code is shown in xml as well ( error has multiple EBUocde )");
		attributeMap.put("JIRA_ID", "BTN-26218");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_G_0037");
		attributeMap.put("SVN_REVISION","95052");	
	}
	public VR_G_0037 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0037",1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		Browser.getBrowserInstance().delay(3);
		/**Enable Show EBU Codes checkbox in Preferences***/
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Show EBU Codes", new String[] { "ON","CheckBox"});
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		/**Import the test plan**/
		try {
			Testplan.accessTestplan().importTestplan("VR_G_037.xml");
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : TestPlan cannot be imported. ", 1, "EQ", 1, 1);
		}
		Browser.getBrowserInstance().delay(10);
		/**Now Schedule file with the test plan imported. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"MXFStreams" + File.separator +"10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_G_037");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/***Wait for task to be finished.**/
		Browser.getBrowserInstance().delay(10);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/***Open Verification Report***/
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/**Switch to Other Window handle.**/
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		/***Navigate to Errors Section**/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/***Now fetch the details of error with the specific synopsis***/
		int ebu =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", 
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("EBUCode") && elem.getText().trim().contains("0241F,0042F")) {
				ebu =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : EBU Codes are shown on VR. ", 1, "EQ", ebu, 1);
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XML");
        Browser.getBrowserInstance().delay(5);

        // Read the downloaded XML and verify EBU codes
        String xmlFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT" +  File.separator+ "10 minutes.mxf.xml";
        BufferedReader br = null;
        String line;
        StringBuilder sb = new StringBuilder();
        try {
            br = new BufferedReader(new FileReader(new File(xmlFilePath)));
            while((line=br.readLine())!= null){
                sb.append(line.trim());
            }
        } catch (Exception e) {
            TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in reading xmlReport. ", 1);
        }
		int flag =0;
		if(sb.toString().contains("0241F,0042F")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : EBU codes are displayed in XML Report. ", 1, "EQ", flag, 1);
		/**Switch back to parent window**/
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0037",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Show EBU Codes", new String[] { "OFF","CheckBox"});
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		/**Delete the imported Test Plan**/		
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_G_037", null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
     }
	  
}