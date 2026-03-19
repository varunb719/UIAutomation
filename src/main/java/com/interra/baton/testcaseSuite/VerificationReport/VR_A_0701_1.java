package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0701_1 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that Template Unavailable is displayed in Verification report and Profile report, if used  template is deleted>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0701_1");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_A_0701_1 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0701_1",	1);
		ReportTemplates.accessReportTemplates().addNewReportTemplate("New Template R1307_1");
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/hantro/Hantro1.mp4";
		/** Profile  files. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
			}catch(Exception e){
				e.printStackTrace();
				}
		/**** Wait for 40 sec. ****/
		Browser.getBrowserInstance().delay(40);
		Profiler.accessProfiler().gotoProfiler();
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Hantro1.mp4");
		 VerificationReport.accessVerificationReport().configureReportDisplay("New Template R1307_1");
		 /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 /** Delete new report. **/
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("New Template R1307_1");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		 Profiler.accessProfiler().gotoProfiler();
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("Hantro1.mp4");
		 
		 ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
	    		try{
	    			if(elem.getAttribute("title").equals("Configure Report Display")){
	    				TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1, "EQ", 
	        					WebUtility.accessWebUtility().clickElement(elem), 1);
	    				break;
	    				}
	    			}catch(Exception e){}
	    		}
			int result = 0;
			WebElement webpopup=SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webpopup)){
				if(elem.getText().contains("Template Unavailable")){
					result = 1;
					break;
				}
			}
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Template Unavailable is displayed in "
				+ "Verification report, if used  template is deleted", 1,"EQ",result, 1);
		 /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0701_1.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			} catch (Exception e) {
				e.printStackTrace();
				}
		}
}
