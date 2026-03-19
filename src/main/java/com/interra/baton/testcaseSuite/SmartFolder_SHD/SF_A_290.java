package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_290 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify on one content location: Verify that option  “ Verify” → “Existing rule” options would not be available unless user dont register a smart folder.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_290");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_290(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase       
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		String folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_289/temp290";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(folder);	
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/2232.mxf", folder);
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
        /** Explore the file for verify */
		Folders.accessFolders().searchFilePathUsingBreadCrumb(folder + "/2232.mxf");
		/** Click on Verify */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Verify");
		
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Verify  |  Select Test Plan']"));
		int count = 0;
		if(!elem.toString().contains("Apply Existing")){
			count = 1;
		}
		this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : Apply Existing is not displayed .......", 1,"EQ",count,1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_290 ..... ",
						1);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\SF_A_290");
	}
}
