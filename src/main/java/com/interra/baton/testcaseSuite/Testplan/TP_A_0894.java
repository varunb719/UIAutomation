package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0894 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to view summary when hover on test plan while scheduling the files.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0894,TP_A_0895");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0894 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0894.",1);
		Browser.getBrowserInstance().setAPIStepMark(1);
		/** Schedule a task. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton"
				+ File.separator + "Baton Customer" + File.separator + "JIRA"+File.separator+"Bayerischer Rundfunk"
				+File.separator+"BTN-28670"+File.separator+"NET-02365 - BR"+File.separator+"151215EXMM00780_P12_FAIL.mxf","", "Normal");
		String summary=null;
		String message=null;
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		int flag=0;
		// Hover over the testplan name
		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			if(elem.getText().contains("MPEG-2 Transport Test Plan") || elem.getText().contains("AllFormatTestPlan"))
			{
				flag++;
				JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
				exc.executeScript("arguments[0].scrollIntoView();", elem);
				List<WebElement> col=ElementParser.accessParser().getListOfChildElements(elem);
				WebElement ele =col.get(1);
				// Hover on testplan name to get testplan summary
				Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
				action.moveToElement(ele).perform();
				// Get summary
				summary=col.get(2).getText();
				TLM.accessTLM().addReport("Report|Testplan description is:,"+summary,1);
				message = col.get(1).getAttribute("title");
				TLM.accessTLM().addReport("Report|Testcase]: Summary obtained on hovering:"+ele.getAttribute("title"), 1);
				TLM.accessTLM().addReport("Report|Testcase]: Both texts obtained are same for:"+elem.getText(), 1, "EQ",message.equals(summary) ? 1:0, 1);
				col.clear();
			}
			if(flag==2)
				break;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Verification done for both testplans", 1, "EQ", flag, 2);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();	

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0894", 1);
	}
}
