package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0029 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a user cannot delete other users rating.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0029,VR_F_0039");
		attributeMap.put("SVN_REVISION","73043");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0029 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0029.",	1);	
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
	/** Open file in VR. **/
	Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
	/** Starting Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
	/** Add rating. **/
	VerificationReport.accessVerificationReport().addReportComment("This report is valid","4");
	/** Finishing Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
	/** Close VR. **/
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	/** Logout and login with planner. **/
	Home.accessHome().batonLogout(1);
	Browser.getBrowserInstance().delay(2);
	Home.accessHome().batonLogin("planner","planner",1);
	TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
	innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
	Browser.getBrowserInstance().delay(3);
	Home.accessHome().editUserPreferancesSettings(innerMap2);
	Browser.getBrowserInstance().delay(3);
	/** Open file in VR. **/
	Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
	/** Starting Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
	/** Click on comment tab  */
	VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");	
	/*******************************************/
	ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj();
	int Comment = -1;
	for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
			ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj())) {
		Table objTable = new Table(elem);
		Comment = objTable.getColIdxOfHeader("Comment");
		if (Comment > 0)
			break;
	}
	int flag = 1;
	outer : for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
			ElementParser.accessParser().processElementAsForm("REPORT_COMMENT_FORM").getElementObj())) {
		Table objTable = new Table(elemObj);
		try {
			if (objTable.getCellInstance(0, Comment).getText().contains("This report is valid")) {
				for(WebElement action : objTable.getElementObjListOfCell(0,4) ){
					try{
//						if(action.getTagName().equals("img")){
//							if(action.getAttribute("src").contains("dots-three-vertical.png") && action.isDisplayed()){
//								flag = 0;
//								break outer;
//								}
//							}
						if(action.getTagName().equals("div")){
							if(action.getAttribute("class").contains("dots-three-vertical") && action.isDisplayed()){
								flag = 0;
								break outer;
								}
							}
						}catch(Exception e){}
					}
				}
			}catch(Exception e){}
		}
	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User cannot delete other users rating.",1,"EQ",flag, 1);
	/** Finishing Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
	/** Close VR. **/
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);

	}

	
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0029",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/** Log out. **/
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
			Browser.getBrowserInstance().delay(3);
		/** Log in**/
		Home.accessHome().batonLogin("admin","admin",1);
     }
	  
}

