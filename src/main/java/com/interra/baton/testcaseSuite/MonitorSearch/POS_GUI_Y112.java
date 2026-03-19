package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y112 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Search on the basis of result after review. (for Success)>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y112");
		attributeMap.put("SVN_REVISION","91580");	
	}
	
	public POS_GUI_Y112(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y112.",1);
		Navigator.navigateTo("TASKS");
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		/**Open VR of Lagi lagi.mp3**/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Lagi lagi.mp3");
		
//		List<WebElement> lagilagifile = SuiteUtility.accessSuiteUtility().getlinkText("Lagi lagi.mp3");
//		for(WebElement elem:lagilagifile)
//		{
//		   if(elem.isDisplayed()){
//			   Browser.getBrowserInstance().delay(5);
//			   WebUtilityNew.accessWebUtilityNew().clickElement(elem);
//		   }
//		}
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Start review**/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		/**Ignore All error in VR.**/
		VerificationReport.accessVerificationReport().ignoreActions("All Errors");
		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(5);
    	WebUtility.accessWebUtility().refreshBrowser();
		
		/**Close the VR**/
		if(!Browser.getBrowserInstance().getDriverInstance().getWindowHandle().equals(parent)) {
			VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}
//    	if(!parent.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
//			objBrowser.getDriverInstance().close();
//		
//    	objBrowser.getDriverInstance().switchTo().window(parent);
  
		/**Refresh browser once.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Success");
     	map1.put("Result", list);
		  
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  //TODO:to reduce Time 
		  Browser.getBrowserInstance().delay(120);
		  
		  internalList=this.conditionCheck();
		  TLM.accessTLM().addReport("[REPORT | executeTestcase] : Obtained List is :"+internalList, 1);
			if(internalList.contains("Lagi lagi.mp3") ){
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y112 ..... ",1); 
     }
}



