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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0449 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user should be able to search task in the search tab based on theresult after review."
				+ "Verify that user should be able to Save the search task based on the Parameter �result after review.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0449,VR_A_0450");
		attributeMap.put("SVN_REVISION","73043");	
	}
	public VR_A_0449 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0449.",	1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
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
		/** Ignoring all Errors from options. **/
		VerificationReport.accessVerificationReport().ignoreActions("All Errors");
    	/** Finishing Review in VR. **/
    	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
    	Browser.getBrowserInstance().delay(5);
    	/** Close VR. **/
    	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Searching for Task by selecting criteria. **/
    	WebUtility.accessWebUtility().refreshBrowser();
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Success");
		map1.put("Result", list);  
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		
		int flag = 0;
		internalList = this.conditionCheck(); internalList.remove("");
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :  List : " + internalList ,1);
		if(internalList.size()==1 && internalList.get(0).equals("10 minutes.mxf")){
			flag+=1;
			}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :  Baton is Displaying the List of Task Whose Result after review is Success.", 1, "EQ", flag, 1);

		/*******************
		 * POS_GUI_R701 *
		 *******************/
		ArrayList<String> list2 = new ArrayList<String>();
		TreeMap<String , String> map2 = new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map22 = new TreeMap<String, ArrayList<String>>();
		list2.add("Global Test Plan");
		map22.put("Test Plan Name", list2);  
		MonitorTask.accessMonitorTask().saveSearchCriteria(map2,map22, "OFF", "10 minute Search");
		/** Navigate to Search tab under Tasks. **/
		Navigator.navigateTo("Search");
			Browser.getBrowserInstance().delay(5);
			WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
			wb = ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY").getElementObj();
			for(WebElement elem:ElementParser.accessParser().getListOfElements("span", wb)){
				if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("10 minute Search")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on   "	+  elem.getAttribute("name") + "..... ",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}

			Browser.getBrowserInstance().delay(2);
			
			/**
			 * Again Checking for the table is displaying the correct Value
			 */
			flag = 0;
			internalList.clear();
			internalList=this.conditionCheck();
			internalList.remove("");
			TLM.accessTLM().addReport(" [ REPORT | TestCase ] :  List : " + internalList ,1);
			if(internalList.size()==1 && internalList.get(0).equals("10 minutes.mxf")){
				flag+=1;
			}
			TLM.accessTLM().addReport(" [ REPORT | TestCase ] :  Baton is Displaying the List of Task Whose Result after review is Success after saving the Search Query......"
					+ " .. ", 1, "EQ", flag, 1);
			
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0449.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		
		 MonitorTask.accessMonitorTask().deleteSearchQuery("10 minute Search");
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
				if(list1.get(0).trim().equals(SuiteUtility.accessSuiteUtility().getValue("File"))) {
					list1.remove(0);
				}
				return list1;
		}
}

