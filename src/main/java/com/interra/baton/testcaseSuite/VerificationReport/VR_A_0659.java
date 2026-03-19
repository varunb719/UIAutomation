package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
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
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0659 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Echo Quality check is added in the search page and search is working fine.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0659"); 
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0659(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0659.",1);
		 String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/POS_GUI_R1135_Echo.xml";
			
			try{
				SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
				}catch(Exception e){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
					return;
				}
		Browser.getBrowserInstance().delay(10);
		 /** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("POS_GUI_R1135_Echo");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
					+ "/Baton/Baton Customer/JIRA/Viacom18 India/BTN-10821/FOR TEST SD.mxf");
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
		/**  **/
		 TreeMap<String , String> map11 = new TreeMap<String, String>();
		 ArrayList<String> list = new ArrayList<String>();
		 TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		 list.add("Echo");
		 map1.put("Audio", list);
		 MonitorTask.accessMonitorTask().searchTasks(map11,map1, "OFF");
		 
		 List<String> internalList= new ArrayList<String>();
		 internalList = this.conditionCheck(); internalList.remove("");
		 if(internalList.size() == 2 && internalList.contains("FOR TEST SD.mxf")) {
			 this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Echo Quality check is added in the search page and search is working fine.", 1, "EQ", 1, 1);
		 } else{
			 this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Echo Quality check is added in the search page and search is working fine.", 1, "EQ", 0, 1);
		 }
		 
		 
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0659.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector export2 = new Vector();
		export2.addElement("POS_GUI_R1135_Echo");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export2);
			}catch(Exception e){
				e.printStackTrace();
				}
	}
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
		  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		  
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}
}
