package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.Set;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_G_0016 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the functionality of buttons for collapsing and expanding left and right pane.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_G_0016");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public VR_G_0016 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0016",	1);
		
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
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan With all check enable");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/bodyguard.mp4");	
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
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().setCheckBox(objBrowser.getDriverInstance().findElement(
				By.xpath("//tr[contains(.,'File')]//input[@type='checkbox']")) ,1);
		
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		// Click On Compare Button
		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Compare");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Compare");
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement	wb = elementparser.getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", wb)){
			System.out.println(e.getText().trim());
			if(e.getText().trim().equals("Compare Reports")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on "+ e.getText() 
				+ " button for Compare Reports Files",1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		WebDriver driver =  Browser.getBrowserInstance().getDriverInstance();
		String parentWindow = driver.getWindowHandle();
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		outer:
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dojoxExpandoWrapper"))
			{
				for(WebElement right_elem : ElementParser.accessParser().getListOfElements("span",elem)){
					if(right_elem.getAttribute("class") != null && 
							right_elem.getAttribute("class").equals("slideinHierarchyRight") && 
									right_elem.getAttribute("title").equals("Hide Content Hierarchy"))
					{
						TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on < Hide Content Hierarchy > icon on right side to hide heirarchy....", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(right_elem), 1);
						break outer;
					}
				}
			}
		}
		
		Browser.getBrowserInstance().delay(10);
		int right_pane_flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dojoxExpandoWrapper"))
			{
				if(elem.getAttribute("style").contains("visibility: hidden;"))
				{
					right_pane_flag++;
				}
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Right side pane heirarchy has been hidden succussfully.......", 1, "EQ",
				right_pane_flag, 1);
		
		
		/* **************************************************************************************************************** */
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		outer:
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dojoxExpandoWrapper"))
			{
				for(WebElement left_elem : ElementParser.accessParser().getListOfElements("span",elem)){
					if(left_elem.getAttribute("class") != null && 
							left_elem.getAttribute("class").equals("slideinHierarchy") && 
								left_elem.getAttribute("title").equals("Hide Content Hierarchy"))
					{
						TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on < Hide Content Hierarchy > icon on left side to hide heirarchy....", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(left_elem), 1);
						break outer;
					}
				}
			}
		}
		
		Browser.getBrowserInstance().delay(10);
		int left_pane_flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dojoxExpandoWrapper"))
			{
				if(elem.getAttribute("style").contains("visibility: hidden;"))
				{
					left_pane_flag++;
				}
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Left side pane heirarchy has been hidden succussfully.......", 1, "EQ",
				left_pane_flag, 2);
		
		driver.close(); //closing child window
		driver.switchTo().window(parentWindow); //cntrl to parent window
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0016",1); 
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
     }
}

