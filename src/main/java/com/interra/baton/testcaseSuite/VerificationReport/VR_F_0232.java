package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0232 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"On uploading 'Only Eyeball QC license' , system alert coming on Health page should not come.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0232, VR_F_0228, VR_F_0237");
		attributeMap.put("SVN_REVISION", "72734");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0232(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0232.", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		// To create the customized license.
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc/interrad All Features.lic";

		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc/interrad_lic_testing_new.lic";

		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BATONVM");
		lic_comment.add("BATONSTANDARD");
		lic_comment.add("BATONDEV");
		lic_comment.add("BATONPartnerDemo");
		lic_comment.add("BATONVMGROUP");
		lic_comment.add("BATONACTIVEVM");
		lic_comment.add("BATONPartnerIntegration");
		lic_comment.add("BATONEvaluation");
		lic_comment.add("BATONDPP");
		lic_comment.add("BATONSCHEDULE");
		lic_comment.add("BATONWATCHFOLDERS");
		lic_comment.add("BATONTESTPLAN");
		lic_comment.add("BATONTESTPLANMANAGE");
		lic_comment.add("BATONXMLREPORT");
		lic_comment.add("BATONTECHPARTNERINTEGRATION");
		lic_comment.add("BATONAPI");
		lic_comment.add("BATONALERTS");

		try {
			SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		/** To upload the license.. **/
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Browser.getBrowserInstance().delay(10);
		// To try to profile the file.
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM.addReport("Clicked on explore registered locations", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport(
						" The File or Folder path is set in " + "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}

		this.objBrowser.objTLM.addReport(" Working for Scheduling of Folder for profiling.", 1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox", "ON", "Backward");
		Folders.accessFolders().clickingProfileTab();
		Browser.getBrowserInstance().delay(2);
		int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("Appropriate license feature is not available.");

		System.out.println("TOASTER GOT IS :::: "+toaster );
	

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User was not able to schedule task for profile with only eyeball qc license...... ",
				1, "EQ",toaster, 1);

		
		// To check the watermark.
		int watMark = 0;
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		if (Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("body")).getAttribute("class")
				.contains("watermarkText")) {
			watMark = 1;
		}

		System.out.println("VALUE OF WATER MARK IS :::: " + watMark);

		// To check in the baton health page.
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
		
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("License");
		
		int flag = 0;
		for (String str : list) {
			if (str.contains(
					"License is expired or is unavailable. Click here to rectify the problem.")) {
				flag = 1;
				break;
			}
		}

		this.objBrowser.objTLM.addReport("[ Testcase | VR_F_0232 ] :  Neither watermark nor alerts on health page found ... ", 1, "EQ",
				(flag == 0 && watMark == 0) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0232.", 1);
		
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc/interrad.lic");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
}