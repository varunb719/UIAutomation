package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0077 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that �Result After Review� would not show if user goes not ignore any error."
				+ "Verify that Baton does not show the option �Ignore All Warning� in �Report/Actions� if it does not have any warning."
				+ "Verify that if we enable the option �Show result after review� in the configure column, then Baton would show reviewed result.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0076,VR_F_0077, VR_F_0078");
		attributeMap.put("SVN_REVISION","73043");	
	}
	public VR_F_0077 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_R712, VR_F_0077,POS_GUI_R714",	1);
		
		
		/** Pre-Requisite for POS_GUI_R714**/
		
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		
		
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		
		Browser.getBrowserInstance().delay(10);		
	
			/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()	+ "/MXFStreams/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		/** POS_GUI_R712**/
		TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");

		int flag = 0;
		TLM.accessTLM().addReport(data2.keySet().toString(),1);
		if(data2.containsKey("Auto QC Result"))
		{
			flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : < Auto QC Result > is not present under Summary before ignoring any errors  ..... ", 1, "EQ", 
				flag, 0);
		
		/** VR_F_0077**/
		
		try
		{
			VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		}
		catch(Exception e)
		{
			VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
			Browser.getBrowserInstance().delay(5);
			VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		}
		
		
    	WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Ignore Errors"))  && elem.isDisplayed()){
    				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
    				}
    			}catch(Exception e){}
    		}
    	
    	
    	int error_options = 0;
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
    		if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("All Errors")) || elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("All Warnings")) 
    				|| elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("All Errors and Warnings")))
    		{
    			error_options++;
    		}
    	}
		
		
    	TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : < All Errors > , < All Warnings > and < All Errors and Warnings > is present under Ignore Error dropdown  ..... ", 1, "EQ", error_options, 3);
		
    	
    	/** POS_GUI_R714**/
    	
    	wb  = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Ignore Errors"))  && elem.isDisplayed()){
    				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
    				}
    			}catch(Exception e){}
    		}
    	
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
    		if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("All Errors")))
    		{
    			TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < All Errors > present under Ignore Error dropdown  ..... ", 1, "EQ", 
    					WebUtility.accessWebUtility().clickElement(elem), 1);
    			break;
    		}
    	}
    	
    	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
    	
    	Browser.getBrowserInstance().delay(10);
    	
    	WebUtility.accessWebUtility().refreshBrowser();
    	
    	VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
    	
    	Browser.getBrowserInstance().delay(10);
    	
    	int error_strike = 0;
		WebElement wb1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj();
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",wb1)){
			if(elem.getAttribute("class").equals("dgrid-row-table dgrid-row-ignored"))
			{
				error_strike++;
			}
			
		}
		System.out.println("Error == "  + error_strike);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Errors has been striked through after ignoring all errors ....... ",1,"EQ", error_strike == 7 ? 1 : 0, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_R712, VR_F_0077,POS_GUI_R714.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		//ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("Detailed Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		
		
		array.clear();
		array.add("Detailed Report");
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
//		ArrayList<NameValuePair>postParameters = new ArrayList<NameValuePair>();	
//		postParameters = new ArrayList<NameValuePair>();
//		postParameters.add(new BasicNameValuePair("postData", "{\"command\":\"restore\",\"templateNames\":\"[\\\"Detailed Report\\\"]\"}"));
//		String ReportTemplateCreate = PureRest.postWithFormData("http://localhost:8080/Baton/Setup/Settings/reporttemplateactions", postParameters );
		
     }
	  
	 
}

