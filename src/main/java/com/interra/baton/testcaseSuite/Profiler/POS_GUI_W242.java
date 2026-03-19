package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W242 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on profiling the given task, a separate node for analog CC data gets created");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W242");
		attributeMap.put("SVN_REVISION","72962");
	}

	public POS_GUI_W242 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W242.",1);
		/** * Profiling a task.* **/
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		Folders.accessFolders().profileTask(SharedPath + "/MXFStreams/TVO/531095.mxf",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		
		/** Navigate to Profile.*/
		Profiler.accessProfiler().gotoProfiler();
		/** Open Profiled task with VR.*/
		VerificationReport.accessVerificationReport().openVRInNewWindow("531095.mxf");

		int cc_left = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
 		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
 			System.out.println(elem.getText());
 			if(elem.getText().contains("Closed Caption"))
 			{
 				cc_left++;
 				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on < Closed Caption > option under heirarchy Tree ",1,"EQ",
 						WebUtility.accessWebUtility().clickElement(elem), 1);
 			}
 		}
		
 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : < Closed Caption > option is available under heirarchy Tree ",1,"EQ",(cc_left == 2) ? 1:0, 1);
 		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
 		LinkedList<String> data1 = new LinkedList<String>();
 		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
		WebElement wb7 = elementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th",wb7)){
			if(elem.getText().equals("") || elem.getText().equals(null)){
				
			}else{
				data1.add(elem.getText());
			}
		}
 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Close Caption Data :  " + data1,1);
 		
 		
 		int cc_section = 0;
 		// This is for 7.3
// 		if(data1.toString().equals("[Duration, CC608 Service Count, CC608 Valid Data, Closed Caption 608 Data, "
// 				+ "Closed Caption 708 Data, CGMS-A Type, CC608 Services, CC608 Language, CC608 Paint Style, "
// 				+ "CC708 Service Count, CC708 Services, CC708 Language, CC708 Paint Style, CC708 Valid Data, "
// 				+ "Program Name, MPA, US TV Parental Guidelines, Canadian English Language Rating, Canadian French Language Rating, "
// 				+ "TimeCode Type, Start TimeCode, Line Ending Sequence]"))
    	// This is for 7.4
// 		if(data1.toString().equals("[Duration, CC608 Service Count, Closed Caption 608 Data, Closed Caption 708 Data, CGMS-A Type, CC608 Services, "
// 				+ "CC608 Language, CC608 Paint Style, CC708 Service Count, CC708 Services, CC708 Language, CC708 Paint Style, Program Name, "
// 				+ "MPA, US TV Parental Guidelines, Canadian English Language Rating, Canadian French Language Rating, "
// 				+ "TimeCode Type, Start TimeCode, Line Ending Sequence]"))
// 		                                  {
// 			                              cc_section = 1 ;
// 		                                                   }
 		if( data1.toString().contains("Duration") && data1.toString().contains("CC608 Service Count") && data1.toString().contains("Closed Caption 608 Data") &&                 
 			   data1.toString().contains("Closed Caption 708 Data") && data1.toString().contains("CGMS-A Type") && data1.toString().contains("CC608 Services") &&    
 				  /*data1.toString().contains("CC608 Language") &&*/ data1.toString().contains("CC608 Paint Style") && data1.toString().contains("CC708 Service Count") &&
 				     data1.toString().contains("CC708 Services") && /*data1.toString().contains("CC708 Language") &&*/ data1.toString().contains("CC708 Paint Style") &&
 				        data1.toString().contains("MPA") && data1.toString().contains("US TV Parental Guidelines") &&  data1.toString().contains("Canadian English Language Rating") &&         
 				          data1.toString().contains("Canadian French Language Rating") && data1.toString().contains("TimeCode Type") && data1.toString().contains("Start TimeCode") && 
 				             data1.toString().contains("Line Ending Sequence") && data1.toString().contains("Program Name") )           
 				     {
 			            cc_section = 1 ;
 		             }
 		
 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : < Closed Caption > section is available under Info section ",1,"EQ",cc_section, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W242.",1);
		/** Delete all Scheduled Profile.*/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
