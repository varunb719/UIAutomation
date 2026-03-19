package com.interra.baton.testcaseSuite.GOTO_FOLDER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AF006 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"To Verify that message should be user friendly if we give path of invalid content location  in edit box of  �Explore a Folder� ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AF006");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_AF006(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AF006", 1);
		TreeMap<String, String> map;
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		TreeMap<String, String> registerCL = new TreeMap<>();
		if (ContentLoc.accessContentLoc().isContentLocationExists(Path, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			registerCL = new TreeMap<>();
			registerCL.put("Name *", "SharedLocation1");
			registerCL.put("Login", "nasrd");
			registerCL.put("Password", "CMmzG^t6HUhw");
			registerCL.put("Location *", new File(SuiteUtility.accessSuiteUtility().get88Location()).toString());

			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", registerCL, null);
			
			Browser.getBrowserInstance().delay(5);
		}

		// To disable the content location.
		String[] contentLoc = new String[1];
		contentLoc[0] = SuiteUtility.accessSuiteUtility().get88Location();
		ContentLoc.accessContentLoc().disableConLocation(contentLoc, 1);
		Navigator.navigateTo("FOLDERS");
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			    if (web.getAttribute("title") != null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			    if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive"
						+ File.separator+"BTN"+File.separator+"Upto_2018"+ File.separator + "Bayerischer Rundfunk"+ File.separator + 
						"BTN-28670" + File.separator + "NET-02365 - BR" + File.separator + "151215EXMM00780_P12_FAIL.mxf");
				web.sendKeys(Keys.ENTER);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "+"Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Registered location is disabled");
		System.out.println("TOASTER IS ::: " + toaster);

		Browser.getBrowserInstance().delay(2);

		TLM.accessTLM().addReport("[ REPORT | POS_GUI_AF015 ] : Correct toaster message found for the disabled content location...", 1,"EQ", flag, 1);
//		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location.");
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AF006", 1);
		String[] contentLoc = new String[1];
//		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		contentLoc[0] = SuiteUtility.accessSuiteUtility().get88Location();
		ContentLoc.accessContentLoc().EnableConLocation(contentLoc, 1);
	}
}