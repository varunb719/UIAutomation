package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebDriver;
public class TP_B_0027 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the version number is displayed correctly in Report Preview."
				+ "Verify the version number being displayed int he verification repo: task summary"
				+ "Verify that the Test plan version name is same in the Search  page as the version name given while creating a Test plan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0027, TP_B_0025,TP_B_0021");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0027 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().importTestplan("AllFormatTP_3_Versions.xml");
		int flag=0;
		
		objBrowser.delay(3);
				
		//schedule file
	
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/MXF";
		String TestPlan = "AllFormatTP_3_Versions";
		String Priority= "Normal";
		String Version = "3";
		Folders.accessFolders().scheduleTaskWithVersion(Path, TestPlan, Priority, Version);		
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		//verify
		objBrowser.delay(3);
		
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		String file="10 minutes.mxf";
		String tpname="AllFormatTP_3_Versions (version 3)";
		
		flag=0;
		TreeMap<String, TreeMap<String, String>> data1 =MonitorTask.accessMonitorTask().getReportPreviewInfo(file,"Task Information");
		System.out.println("DATA>"+data1.toString());
		 if(data1.get("Task Information").get("Test Plan").contains(tpname)){
			 flag++;
		 }

		TLM.accessTLM().addReport("[ REPORT | TP_B_0027 ] :  VERIFICATION OF TASK VERSION NUMBER IN THE REPORT SUMMARY PAGE. ",1, "EQ",flag, 1);

		//TP_B_0025
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1); 
		
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		
		try {
			if (windowdata != null) {
				this.objBrowser.objTLM.addReport("STEP :Verification report is opened successfully.", 0, "EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport("STEP : Verification report is opened successfully.", 0, "EQ", 0, 1);
			}
		} catch (Exception e) {
		}
	
		flag = 0;
		TreeMap<String, String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		System.out.println(data2);
	
		if(data2.get("Test Plan").equals("AllFormatTP_3_Versions [ (version 3) Level: 3 (Full Decoding) ]"))
			flag=1;
		
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : VERIFICATION OF TEST PLAN NAME WITH VERSION BEING SHOWN CORRECTLY.", 1,
				"EQ", flag, 1);
		
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
		//TP_B_0021
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ elem.getText().trim() + " .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		
		//To hide the Search Page left side 
		ElementParser elementparser4 = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb4 = elementparser4.getElementObj();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("ALL", wb4);
		for(WebElement e:l){
			
			if(null!=e.getAttribute("title") && e.getAttribute("title").equals("Hide Saved Searches")){
				e.click();
				break;
			}
		}
		
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(elem.getText().equals("Choose Test Plans"))
			{	WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		
		
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(elem.getText().contains("AllFormatTP_3_Versions"))
			{	
				for(WebElement e : ElementParser.accessParser().getListOfElements("div", elem))
				{
					if(e.getText().equals("0 version(s) selected"))
					{	WebUtility.accessWebUtility().clickElement(e);
						break;
					}
				}
			
			}
		}
		
		flag = 0;
		wb= ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		System.out.println("Popup text>" + wb.getText());
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", wb))
		{
			if(elem.getText().equals("3"))
				flag=1;
				
		}
		
		TLM.accessTLM().addReport("[ REPORT | TP_B_0021 ] :  VERIFICATION OF TEST PLAN VERSION IN SEARCH PAGE. ",1, "EQ",flag, 1);

	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0027 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("AllFormatTP_3_Versions");
}
	  
	  
}