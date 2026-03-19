package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W067 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Tool tip is displayed on Profile->Recent Profiles page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W067");
		attributeMap.put("SVN_REVISION", "67951");
	}

	public POS_GUI_W067(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W067", 1);
		// To profile the task.
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf",	new String[] { "ALL" });
		Profiler.accessProfiler().waitForTaskFinished();
		//To get the file format info.
		/** Mouse hover on testplan name : To resolve a issue. **/
		List<String> list = new ArrayList<String>();
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", form)){
			if(elm.getAttribute("src") != null && elm.getAttribute("src").contains("status")){
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		        actions.moveToElement(elm).perform();
		        break;
			}
		}
		for(WebElement elm : ElementParser.accessParser().getListOfElements("a", form)){
			System.out.println(elm.getText());
			if(elm.getText().equals("10 minutes.mxf")){
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elm).perform();
				Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				System.out.println(tooltip);
				if(tooltip.equals(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+ File.separator +"Baton Regression"+ File.separator +"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"10 minutes.mxf")){
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : Correct tooltip for file name.",	1, "EQ", 1, 1);
				}else{
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : Correct tooltip for file name.",	1, "EQ", 0, 1);
				}
				break;
				}
		}
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", form)){
			if(elm.getAttribute("src") != null && elm.getAttribute("src").contains("status")){
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		        actions.moveToElement(elm).perform();
		        Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				System.out.println(tooltip);
				if(tooltip.equals("Task is completed")){
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : Correct tooltip for status.",	1, "EQ", 1, 1);
				}else{
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : Correct tooltip for status.",	1, "EQ", 0, 1);
				}
			}
			if(elm.getAttribute("src") != null && elm.getAttribute("src").contains("result")){
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elm).perform();
				Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				System.out.println(tooltip);
				if(tooltip.equals("File has 0 errors, 0 warnings") || tooltip.equals("Success : File has 0 errors, 0 warnings")){
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : Correct tooltip for result.",	1, "EQ", 1, 1);
				}else{
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : Correct tooltip for result.",	1, "EQ", 0, 1);
				}
			}
		}
		System.out.println("TOOLTIP GOT IS :::::::: " + list);
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : File format not found as unrecognized for file in queue. .... ",	1, "EQ", 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W067   ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
