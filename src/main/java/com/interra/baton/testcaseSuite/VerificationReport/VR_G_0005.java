package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_G_0005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify the functionality of button Summary tab  present at top of comparison window of VR.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_G_0005");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public VR_G_0005(Browser browser) {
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
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0005", 1);
		//To delete other running files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Schedule file. **/
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("QuickTime MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		verifyFileParams.clear();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(5);
    	SuiteUtility.accessSuiteUtility().setCheckBox(objBrowser.getDriverInstance().findElement(
				By.xpath("//tr[contains(.,'File')]//input[@type='checkbox']")) ,1);
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		// Click On Compare Button
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Compare");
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
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser()
				.processElementAsForm("TABLIST").getElementObj())) {

			if (elem.getText().equals("Summary")) {
				this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Summary tab" + " .. ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;

			}
		}
		Browser.getBrowserInstance().delay(2);
		int count = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", ElementParser.accessParser()
				.processElementAsForm("VR_SUMMARY_PANE").getElementObj())) {
			if(elem.getText().equals("Field") || elem.getText().equals("Left") || 
					elem.getText().equals("Right") || elem.getText().equals("#.")){
				count += 1 ;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : the functionality of button 'Summary' tab  present at top of "
				+ "comparison window of VR found to be correct",1, "EQ", count > 4 ? 1 : 0, 1);
		
		objBrowser.getDriverInstance().close();
		objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0005", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}