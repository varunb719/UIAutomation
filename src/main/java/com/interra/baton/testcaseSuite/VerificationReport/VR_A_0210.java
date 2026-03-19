package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0210 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that bvr icon has been changed in recent task page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0210");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0210 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0210", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/H264Bitstreams/2ii/football_3000.264");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/** To go to the Tasks tab.. */
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
//			if(null != elm.getAttribute("src") && elm.getAttribute("src").contains("dots-three-vertical.png")){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("task_three_vertical_dots")){
				elm.click();
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on the dots", 1);
				break;
			}
		}
		
		String tooltip = null;
		WebElement form = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", form)){
			if(elm.getText().contains("BVR Report")){
				tooltip = this.getToolTipMessage(elm, true);
			}
		}
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : BVR REPORT AND ITS TOOLTIP SUCCESSFULLY FOUND ...... ", 1, "EQ", (tooltip.contains("Play this file in Baton Media Player") ? 1 : 0), 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_A_0210", 1);
	}
	
	private final String getToolTipMessage(WebElement elem, boolean tooltipType) {
		if(tooltipType) {
			this.focusElement(elem);
			this.objBrowser.delay(3);
			WebElement FormObj = Browser.getBrowserInstance().getDriverInstance().findElement(By.id("dijit__MasterTooltip_0"));
			return FormObj.getText();
		}
		else {
			return elem.getAttribute("title");
		}
	}
	
	private final void focusElement(WebElement elem) {
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(elem).perform();
		this.objBrowser.delay(7);
	}
}
