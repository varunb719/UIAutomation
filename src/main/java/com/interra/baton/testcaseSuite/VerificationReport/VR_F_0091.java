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
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0091 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user should be able to search task in the search tab based on the �result after review� from other user");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0091,VR_F_0089");
		attributeMap.put("SVN_REVISION","73043");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0091 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0091.",	1);	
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
	Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
	/** Starting Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
	VerificationReport.accessVerificationReport().ignoreActions("All Errors");
	/** Finishing Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
	/** Close VR. **/
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
	/** Logout and login with Admin. **/
	Home.accessHome().batonLogout(2);
	Browser.getBrowserInstance().delay(2);
	Home.accessHome().batonLogin("admin","admin",1);
	Browser.getBrowserInstance().delay(2);
	/** Searching for Task by selecting criteria. **/
	TreeMap<String , String> map= new TreeMap<String, String>();
	List<String> internalList= new ArrayList<String>();
	ArrayList<String> list=new ArrayList<String>();
	TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
	list.add("Success");
	map1.put("Result", list);  
	MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
	
	int flag = 0;
	internalList=this.conditionCheck(); internalList.remove("");
	if(internalList.size()==1 && internalList.get(0).equals("10 minutes.mxf")){
		flag+=1;
	}
	TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Baton is Displaying the List of Task "
			+ "Whose Result after review is Success.", 1, "EQ", flag, 1);
	if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
		return;
	}
	Browser.getBrowserInstance().delay(2);
	SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
	/** Open file in VR. **/
	Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
	HashMap<String , HashMap<String , String >> validate1 = VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
	System.out.println(validate1);
	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit trial Data : " +validate1,1);
	SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Test Plan Manager");
	if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"All errors ignored by %(user)s\""))){
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
				+ "available in error description tab.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
					+ "available in error description tab.",1,"EQ",0, 1);
			}
	/** Close VR. **/
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
	}

	
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0091",1); 
		
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/** To logout and login with admin. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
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
		  ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		  WebElement wb = elementparser.getElementObj(); 
		  List<WebElement> list = new ArrayList<WebElement>();
		  //				Rows per page is not working fine so thats why need to change to 100 
		  list = ElementParser.accessParser().getListOfElements("option",wb);
		  for (WebElement elem : list){
			  if(elem.getText().equals("100")){
				  WebUtility.accessWebUtility().clickElement(elem);
			  }
		  }
		  List<String> list1= new ArrayList<String>();
		  List<WebElement> l= new ArrayList<WebElement>();
		  l=ElementParser.accessParser().getListOfElements("table",
				  ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());

		  for (WebElement elem : l){
			  Table objTable = new Table(elem);  

			  for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
				  System.out.println(ele.getText());
				  list1.add(ele.getText());
			  }
		  }

		  list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		  if(!list1.get(0).trim().equals("10 minutes.mxf")) {
			  list1.remove(0);
		  }
		  return list1;
	  }
}

