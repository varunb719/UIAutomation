package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_G_0017 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Only in Left and Only in Right sub window works properly while comparing 2 VR.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_G_0017");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public VR_G_0017 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0017",	1);
		
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		//Getting File Heading index 
		String[] TaskName = {"Shakira.mp4","10 minutes.mxf"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		
		/**
		 * Click on Compare arrow button.
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").equals("arrowicon") && null != elem.getAttribute("name") && elem.getAttribute("name").equals("Compare")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on arrow button on Compare. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Compare reports.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("compareReportText") && elem.getText().trim().equalsIgnoreCase("Compare Reports")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Compare Reports . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
//		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  Compare Button....", 1, "EQ",
//				WebUtility.accessWebUtility().selectPopupFormButton(wb,"comparebtn") == 1 ? 1 : 0, 1);
		
		WebDriver driver =  Browser.getBrowserInstance().getDriverInstance();
		String parentWindow = driver.getWindowHandle();
		Set<String> handles =  driver.getWindowHandles();
		for(String windowHandle  : handles)
		{
			if(!windowHandle.equals(parentWindow))
			{
				driver.switchTo().window(windowHandle);
			}
		}
		
		int right_title_flag = 0;
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
			if(elem.getAttribute("class").contains("hierRightCol dojoxExpandoRight"))
			{
				WebElement right_child = ElementParser.accessParser().getFirstChildElement(elem);
				if(right_child.getAttribute("class") != null && 
						right_child.getAttribute("class").equals("dojoxExpandoTitle") 
							&&  right_child.getText().equals("10 minutes.mxf"))
				{
					right_title_flag++;
				}
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Right side pane title is showing 1st file scheduled name.......", 1, "EQ",
				right_title_flag, 1);
		
		int left_title_flag = 0;
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb))
		{
			if(elem.getAttribute("class").contains("hierLeftCol dojoxExpandoLeft"))
			{
				WebElement left_child = ElementParser.accessParser().getFirstChildElement(elem);
				if(left_child.getAttribute("class") != null && 
						left_child.getAttribute("class").equals("dojoxExpandoTitle") 
							&&  left_child.getText().equals("Shakira.mp4"))
				{
					left_title_flag++;
				}
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Left side pane title is showing 2nd file scheduled name.......", 1, "EQ",
				left_title_flag, 1);
		
		
/* **************************************************************************************************************** */
		
		
		String right_contents = null;
		String left_contents = null;
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
			if(elem.getAttribute("class").contains("hierRightCol dojoxExpandoRight"))
			{
				List<WebElement> right_heirarchy = ElementParser.accessParser().getListOfChildElements(elem);
				for(int i = 0; i < right_heirarchy.size(); i++)
				{
					right_contents = right_heirarchy.get(i).getText();
					TLM.accessTLM().addReport(right_contents, 1);
				}
			}
		}
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb))
		{
			if(elem.getAttribute("class").contains("hierLeftCol dojoxExpandoLeft"))
			{
				List<WebElement> left_heirarchy = ElementParser.accessParser().getListOfChildElements(elem);
				for(int i = 0; i < left_heirarchy.size(); i++)
				{
					left_contents = left_heirarchy.get(i).getText();
					TLM.accessTLM().addReport(left_contents, 1);
				}
			}
		}
		
		int content_check = 0;
		if(!(right_contents.contentEquals(left_contents)))
		{
			content_check++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Left side contents and Right side contents are not matching as expected.......", 1, "EQ",
				content_check, 1);
		

		driver.close(); //closing child window
		driver.switchTo().window(parentWindow); //cntrl to parent window
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0017",1); 
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
     }
}

