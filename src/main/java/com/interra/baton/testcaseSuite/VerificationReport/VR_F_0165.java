package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0165 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to ignore a group of errors after start review.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID","VR_F_0165,VR_F_0166");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0165(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0165.", 1);
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Wait for task finished. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);
		/**  Select Detailed report from Configure Report dropdown. **/
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		/**  Switch to Errors Tab. **/
		//VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Start the review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Click done on specific node. **/
		Browser.getBrowserInstance().delay(2);
		WebElement form = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elem.getAttribute("trackname") && elem.getAttribute("trackname").equals("MPEG2 Video (ID=2,Parent=2)")) {
				System.out.println(elem.getAttribute("trackname"));
				for (WebElement elm : ElementParser.accessParser().getListOfElements("div", elem)) {
					if (null != elm.getAttribute("class")
							&& elm.getAttribute("class").contains("trackErrorActionIcon")) {
						TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on the track icon", 1,"EQ",
								WebUtility.accessWebUtility().clickElement(elm),1);
						break outer;
					}
				}
			}
		}
		/** Ignore the issues. **/
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elm.getText().contains("Ignore errors")) {
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on Ignore errors option", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elm),1);
				break;
			}
		}
		/** Finish the review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/**  Switch to Errors Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Validated : issue should be **/
		Browser.getBrowserInstance().delay(5);
		String message = null;
		try{
			message = Browser.getBrowserInstance().getDriverInstance().findElement(
					By.xpath("//div[@trackname='MPEG2 Video (ID=2,Parent=2)']//span[normalize-space(text())='4 errors (ignored-4), 0 warnings']")).getText();
			} catch(Exception e){
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : Exception : " + e.toString(), 1);
			}
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Successfully ignored it the errors", 1,"EQ", message.equals("4 errors (ignored-4), 0 warnings")?1:0, 1);
		WebUtility.accessWebUtility().refreshBrowser();
		/**  Switch to Errors Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Start the review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		
		/** Click done on specific node. **/
		Browser.getBrowserInstance().delay(2);
		WebElement rform = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("div", rform)) {
			if (null != elem.getAttribute("trackname") && elem.getAttribute("trackname").equals("MPEG2 Video (ID=2,Parent=2)")) {
				System.out.println(elem.getAttribute("trackname"));
				for (WebElement elm : ElementParser.accessParser().getListOfElements("div", elem)) {
					if (null != elm.getAttribute("class")
							&& elm.getAttribute("class").contains("trackErrorActionIcon")) {
						TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on the track icon", 1,"EQ",
								WebUtility.accessWebUtility().clickElement(elm),1);
						break outer;
					}
				}
			}
		}
		/** Ignore the issues. **/
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elm.getText().contains("Restore errors")) {
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on Ignore errors option", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elm),1);
				break;
			}
		}
		/** Finish the review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/**  Switch to Errors Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Validated : issue should be **/
		Browser.getBrowserInstance().delay(5);
		String rmessage = null;
		try{
		rmessage = Browser.getBrowserInstance().getDriverInstance().findElement(
				By.xpath("//div[@trackname='MPEG2 Video (ID=2,Parent=2)']//span[normalize-space(text())='4 errors, 0 warnings']")).getText();
		} catch(Exception e){
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : Exception : " + e.toString(), 1);
		}
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Successfully restore it the error", 1,"EQ", rmessage.equals("4 errors, 0 warnings")?1:0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0165.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("OFF");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
	}
}