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

public class VR_F_0163 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to add comments to a group of errors after start review.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID","VR_F_0163");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0163 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0163.", 1);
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
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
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
			if (elm.getText().contains("Add comment")) {
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on Add comment option", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elm),1);
				break;
			}
		}
		/** Comment on error. **/
		WebElement popwb = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		/** Switch to iFrame to enter comment. */
		for (WebElement ele : ElementParser.accessParser().getListOfElements("iframe",popwb)){
			try{
				if(ele.getAttribute("class").equals("dijitEditorIFrame")){
					this.objBrowser.getDriverInstance().switchTo().frame(ele);
				}
			}catch(Exception e){}
		}
		WebElement wb = ElementParser.accessParser().processElementAsForm("IFRAME").getElementObj();
		for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
			if(ELEM.getAttribute("contenteditable").equals("true")){
				TLM.accessTLM().addReport(" [ REPORT | VR ] : Node level comment has been entered into the textbox ....... ",1,"EQ", 
						WebUtility.accessWebUtility().setElementText(ELEM, "Added comment for F163"),1);
				break;
			}
		}
		/** Switch back to Top Window. */
		this.objBrowser.getDriverInstance().switchTo().defaultContent();
		popwb = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/** Click on Submit button. */
		outer:
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popwb)){
			if(Elem.getText().equals("Submit")){
				TLM.accessTLM().addReport(" [ REPORT | VR ] : Clicked on Submit Button sucessfully",1,"EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break outer;
			}
		}
		/** Finish the review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/**  Switch to Errors Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/** Validated : count comments **/
		int node_comment_flag = 0;
		WebElement Vform = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		for(WebElement error_elem : ElementParser.accessParser().getListOfElements("td", Vform)){
			if(error_elem.getAttribute("class") != null &&
					error_elem.getAttribute("class").contains("dgrid-cell dgrid-column-description field-description")){
				if(error_elem.getText().contains("Comments:")){
					node_comment_flag++;
					}
				if(error_elem.getText().contains("Added comment for F163")){
					node_comment_flag++;
					}
				}
			}
		System.out.println(node_comment_flag);
		TLM.accessTLM().addReport(" [ REPORT | VR ] : Comment is appearing on all errors......",1,"EQ",
				node_comment_flag, 8);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0163.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}