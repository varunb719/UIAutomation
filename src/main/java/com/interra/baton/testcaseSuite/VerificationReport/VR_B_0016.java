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
import com.interra.baton.library.appSpecificLib.Accounts;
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

public class VR_B_0016 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that in verification summary and error tab, info field is displayed with count>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_B_0016");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_B_0016 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0016.",1);
		 /** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Global Test Plan With all check enable");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath()
				 + "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258/black.mpg");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 WebUtility.accessWebUtility().refreshBrowser();
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 Browser.getBrowserInstance().delay(5);
		 /** Validation Point : at report preview.**/
		 int flag = 0;
		 TreeMap<String, TreeMap<String,String>> data = MonitorTask.accessMonitorTask().getReportPreviewInfo("black.mpg", "File Info");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data for All Pass : " + data ,1);
		 if( data.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("Result")).equals(SuiteUtility.accessSuiteUtility().
				 getValue("Failure")+" ("+SuiteUtility.accessSuiteUtility().getValue("File has")+" 25 "+SuiteUtility.accessSuiteUtility().
				 getValue("errors")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("warnings")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("infos")+")") ){
			 flag = 1;
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report Preview page, info field is displayed with count." ,1,"EQ",flag, 1);
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("black.mpg");
		 /** Validation Point : at Summary page.**/
		 TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("black.mpg");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary Data : " + Summarydetails ,1);
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(taskType)s", "Task");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "25");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "1");
		 /** japanese **/
//		 フェイル (ファイルに25個のエラーがあります, 1 ワーニング, 1インフォ)
//		 フェイル (ファイルに25個のエラーがあります, 1 ワーニング, 1 情報)
		 System.out.println(Summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()));
		 System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Failure\"")+
				 " ("+SuiteUtility.accessSuiteUtility().getValue("\"File has %(errors)s errors\"")+", "+SuiteUtility.accessSuiteUtility().
				 getValue("\"%(warnings)s warnings\"")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("infos")+")");
		 if(Summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()).equals(SuiteUtility.accessSuiteUtility().getValue("\"Failure\"")+
				 " ("+SuiteUtility.accessSuiteUtility().getValue("\"File has %(errors)s errors\"")+", "+SuiteUtility.accessSuiteUtility().
				 getValue("\"%(warnings)s warnings\"")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("infos")+")")){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : verification summary, info field is displayed with count",1,"EQ",1, 1);
			 }
		 else{
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : verification summary, info field is displayed with count",1,"EQ",0, 1);
			 }
		 /** Validation Point : at Error page.**/
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 Browser.getBrowserInstance().delay(10);
		 int errorCount = 0 ;
		 //first letter is capital in portuguese
			WebElement wbElem = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE").getElementObj();
			for (WebElement elm :ElementParser.accessParser().getListOfElements("span",wbElem)){
				if(elm.getAttribute("data-dojo-attach-point") != null && elm.getAttribute("data-dojo-attach-point").equals("titleNode")){
					/** japanese **/
//					MPEG2 Video (ID=224) 17 エラー, 1 ワーニング, 1 インフォ
//					17 エラー, 1 warnings, 1 info
					System.out.println(elm.getText());
					System.out.println("17 "+SuiteUtility.accessSuiteUtility().getValue("errors")+", 1 "+SuiteUtility.accessSuiteUtility().
							getValue("\"warnings\"")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("\"info\"")+"");
					if(elm.getText().contains("17 "+SuiteUtility.accessSuiteUtility().getValue("errors")+", 1 "+SuiteUtility.accessSuiteUtility().
							getValue("\"warnings\"")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("\"info\"")+"")){
						errorCount = 1 ;
						break;
					}
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : verification error tab, info field is displayed with count" ,1,"EQ",errorCount, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0016.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
