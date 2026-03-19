package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0037 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that if checks  (Check ID : 4043) are disable , no errors are reported for the same.>"
				+ "Verify that if checks  (Check ID : 13658) are disable , no errors are reported for the same");
		attributeMap.put("JIRA_ID", " BTN-28670");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0037,TP_O_0041");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_O_0037(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_O_0037 , TP_O_0041", 1);
		// Schedule a file   Use A
		
		
		System.out.println("\\\\192.168.4.88\\JiraStreamArchive\\BTN\\Upto_2018\\Bayerischer Rundfunk\\BTN-28670\\NET-02365 - BR\\151215EXMM00780_P12_FAIL.mxf");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive"
				+ File.separator + "BTN" + File.separator + "Upto_2018"+File.separator+"Bayerischer Rundfunk"
				+File.separator+"BTN-28670"+File.separator+"NET-02365 - BR"+File.separator+"151215EXMM00780_P12_FAIL.mxf","Material eXchange Format (MXF) Test Plan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("151215EXMM00780_P12_FAIL.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		int flag=0;
		//Click expand all
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")&& wb.isDisplayed()){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("td", wb))
		{
			if(elem.getText().equals("Edit Unit count and Container Duration mismatch error."))       
			{
				flag=1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Error not reported", 1, "EQ", flag,0);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** TP_O_41**/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive"
				+ File.separator + "BSP" + File.separator + "Upto_2018"+File.separator+"iNDEMAND"
				+File.separator+"BSP-529"+File.separator+"InDemand_CC_Conformance"+File.separator+"3sh_ep103_walesCC_right_cc.mpg","MPEG-2 Transport Test Plan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("151215EXMM00780_P12_FAIL.mxf");

		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		flag=0;
		//Click expand all
		for(WebElement wb1:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb1.getAttribute("data-dojo-attach-point")!=null && wb1.getAttribute("data-dojo-attach-point").equals("expandAll")&& wb1.isDisplayed()){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		wb = elementparser.getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("td", wb))
		{
			if(elem.getText().equals("ATSC A/53 user data and SCTE 20 user data are not interleaved in correct order."))       
			{
				flag=1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Error not reported", 1, "EQ", flag,0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0037.",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

	}
}
