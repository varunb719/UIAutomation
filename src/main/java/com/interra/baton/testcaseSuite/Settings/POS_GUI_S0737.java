package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0737 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify ordering with profile report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0737");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0737(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0737", 1);

		/*******************
		 * POS_GUI_S0540*
		 *******************/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "REPORT737", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("REPORT737");

		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);

		Browser.getBrowserInstance().delay(3);

		ArrayList<String> list = new ArrayList<>();
		list.add("Errors");
		list.add("Info");
		this.ChangeTabSequence_HTMLREPORT(list);
		
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);

		// Schedule File
	
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(	SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/TestStreams/MXF/10 minutes.mxf");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,	1);
				return;
				}

		Browser.getBrowserInstance().delay(20);
		
		Profiler.accessProfiler().gotoProfiler();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");

		VerificationReport.accessVerificationReport().configureReportDisplay("REPORT737");

		// Verify the sequence of the tabs
			int flag = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB");
		  wb = Elemantparse.getElementObj();
		 List<WebElement> righttablist = new ArrayList<>();
		 righttablist = ElementParser.accessParser().getListOfElements("li", wb);
		if(list.get(0).equals(righttablist.get(0).getAttribute("name")) && list.get(1).equals(righttablist.get(1).getAttribute("name"))){	
		 flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : All the tabs have been removed from the report", 1, "EQ",
				flag , 1);
		

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	private void ChangeTabSequence_HTMLREPORT(ArrayList<String> list) {
		
		WebElement wb = null;
		for(String items : list){
			wb = ElementParser.accessParser().processElementAsForm("TABORDERCONTAINER").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("li", wb)){
			if(elem.getText().equals(items)){
				outer :for(WebElement childs : ElementParser.accessParser().getListOfElements("img", elem)){
//					if(childs.getAttribute("src")!=null && childs.getAttribute("src").contains("move-top.png")){
//						TLM.accessTLM().addReport(
								if(childs.getAttribute("class")!=null && childs.getAttribute("class").contains("task_icon_move_top")){
									TLM.accessTLM().addReport(
								" [ REPORT | POS_GUI_S0737] :CLicked on the up icon for tab"+ list  +" to move the up ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(childs), 1);
						break outer;
					}
				}
				
			}
		}
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0737.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("REPORT737");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);

	}
}