package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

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

public class POS_GUI_Y111 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Search on the basis of result after review. (for Failure)>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y111");
		attributeMap.put("SVN_REVISION","91580");	
	}
	
	public POS_GUI_Y111(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y111 ..... ",1);
		Navigator.navigateTo("TASKS");
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Open VR of Profile.gxf**/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Profile.gxf");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		/**Ignore error in VR.**/
		HashMap<String ,String> data = new HashMap<String ,String>();
		data.put("nodename", "MPEG2 Video");
		data.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Ignore this error", null);

		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(5);
    	WebUtility.accessWebUtility().refreshBrowser();
    	
    	VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
    	WebElement wb1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj();
		int error_strike = 0;
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("table",wb1)){
			if(elem1.getAttribute("class").equals("dgrid-row-table dgrid-row-ignored"))
			{
				error_strike=1;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | VR ] : Errors has been ignored successfully .",1,"EQ", error_strike, 1);
		
		/**Close the VR**/
		if(!Browser.getBrowserInstance().getDriverInstance().getWindowHandle().equals(parent)) {
			VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}
		/**Refresh browser once.**/
		WebUtility.accessWebUtility().refreshBrowser();
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Failure");
     	map1.put("Result", list);
		  
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  //TODO:to reduce Time 
		  Browser.getBrowserInstance().delay(120);
		  
		  internalList=this.conditionCheck();
		  TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained List is :"+internalList, 1);
			if(internalList.contains("Profile.gxf") ){
				 TLM.accessTLM().addReport(
							" [ REPORT | executeTestcase ] :  user can search a task  present in Recent Tasks on basis of task id..........."
									 + " .. ", 1, "EQ", 1, 1);
					return;
			}
			 TLM.accessTLM().addReport(
						" [ REPORT | executeTestcase ] : user can search a task  present in Recent Tasks on basis of task id............"
								 + " .. ", 1, "EQ", 0, 1);
			  }
			
		/**
		 * This method is used to verify the result
		 */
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
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y111 ..... ",1); 
     }
}


