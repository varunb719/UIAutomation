package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0027 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that User can rate a verification report and same gets reflected in recent task page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0027,VR_F_0056,VR_F_0057");
		attributeMap.put("SVN_REVISION","72734");	
	}
	public VR_F_0027 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0027.",	1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 VerificationReport.accessVerificationReport().addReportComment("my comment" , "4");
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		System.out.println(validate1);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(rating)s", "4");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(comment)s", "my comment");
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Anonymous");
			System.out.println(" Report  ==  "   + validate1.get("1").get("Comment")   );
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Report rating of %(rating)s is given by %(user)s \"").replace("\"", "")+
					SuiteUtility.accessSuiteUtility().getValue("\"and added comment as: %(comment)s\"").replace("\"", ""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}else{
			System.out.println(validate1.get("1").get("Comment")   );

			System.out.println( SuiteUtility.accessSuiteUtility().getValue("\"Report rating of %(rating)s is given by %(user)s \"").replace("\"", "")+
					SuiteUtility.accessSuiteUtility().getValue("\"and added comment as: %(comment)s\"").replace("\"", "") );
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Report rating of %(rating)s is given by %(user)s \"").replace("\"", "")+
					SuiteUtility.accessSuiteUtility().getValue("\"and added comment as: %(comment)s\"").replace("\"", ""))){
//			if(validate1.get("1").get("Comment").equals("Report rating of 4 is given by Administrator and added comment as: my comment")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Select Ration Column.**/
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
//		ColumnsToRemove.add("Rating");
//		ColumnsToRemove.add(SuiteUtility.accessSuiteUtility().getValue("\"Rating\"").replace("\"", ""));
//		AddRemove.put("ADD", ColumnsToRemove);
//		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Rating", 1);
//		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/** Validate rating. **/
		int File = -1;
		int Rating = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			try{
			Table objTable = new Table(elem);
			File = objTable.getColIdxOfHeader("File");
			Rating = objTable.getColIdxOfHeader("Rating");
			if (File > 0 && Rating > 0)
				break;
			}catch(Exception e){}
		}
		/* Enter Value in Required Combo. */
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				if (objTable.getCellInstance(0, File).getText().equals("10 minutes.mxf")){
					if(objTable.getCellInstance(0, Rating).getText().equals("4")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can rate a verification report and same gets "
								+ "reflected in recent task page.",1,"EQ",1, 1);
						return;
						}
					}
				}catch(Exception e){}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can rate a verification report and same gets "
				+ "reflected in recent task page.",1,"EQ",0, 1);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0027.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}

