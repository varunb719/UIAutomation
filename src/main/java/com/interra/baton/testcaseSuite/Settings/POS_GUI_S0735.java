package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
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
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0735 {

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
		attributeMap.put("SCENARIO",
				"Verify that if few tab are not selected in the report , then also order is maintained of sequence for HTML Report setting"
						+ "Verify that two new report template are present in configure report display and Report Settings in preferences"
						+ "Verify that sequence for HTML Report changes according to the provided order in Define tab sequence for HTML Report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0735, POS_GUI_S0719, POS_GUI_S0734");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0735(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0735, POS_GUI_S0719", 1);

		/*******************
		 * POS_GUI_S0540*
		 *******************/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "REPORT735", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("REPORT735");

		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);

		Browser.getBrowserInstance().delay(3);

		wb = ElementParser.accessParser().processElementAsForm("CHECKBOXTREE_REPORTTEMPLATE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Content Layout", "CheckBox", "OFF", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Statistics", "CheckBox", "OFF", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Timeline", "CheckBox", "OFF", "Forward");

		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);

		// Schedule File

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"MXF"+File.separator+"10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");

		VerificationReport.accessVerificationReport().configureReportDisplay("REPORT735");

		// Verify the tabs are not present
		int flag = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB");
		 wb = Elemantparse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
				if (elem.getAttribute("title")!=null && elem.getAttribute("title").equals("Content Layout") && elem.isDisplayed()){
					flag++;
					
				}
				if (elem.getAttribute("title")!=null && elem.getAttribute("title").equals("Audio Timeline") && elem.isDisplayed()){
					flag++;				
								
				}
				if (elem.getAttribute("title")!=null && elem.getAttribute("title").equals("Statistics") && elem.isDisplayed()){
					flag++;
				}
					
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : All the tabs have been removed from the report", 1, "EQ",
				flag > 0 ? 0 : 1, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		ReportTemplates.accessReportTemplates().openReportTemplate("REPORT735");

		 wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);

		Browser.getBrowserInstance().delay(3);

		wb = ElementParser.accessParser().processElementAsForm("CHECKBOXTREE_REPORTTEMPLATE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Content Layout", "CheckBox", "ON", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Statistics", "CheckBox", "ON", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Timeline", "CheckBox", "ON", "Forward");

		
		//Change the order of tabs
		ArrayList<String> list = new ArrayList<>();
		list.add("Errors");
		list.add("Info");
		this.ChangeTabSequence_HTMLREPORT(list);
		
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		
		
		VerificationReport.accessVerificationReport().configureReportDisplay("REPORT735");

		// Verify the sequence of the tabs
			flag = 0;
		 Elemantparse = ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB");
		  wb = Elemantparse.getElementObj();
		 List<WebElement> righttablist = new ArrayList<>();
		 righttablist = ElementParser.accessParser().getListOfElements("li", wb);
		if(list.get(0).equals(righttablist.get(0).getAttribute("name")) && list.get(1).equals(righttablist.get(1).getAttribute("name"))){	
		 flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : All the tabs have been removed from the report", 1, "EQ",
				flag , 1);
		

		// POS_GUI_S0719

		Home.accessHome().clickDropdown("My Preferences");
		WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> list1 = ElementParser.accessParser().getListOfElements("a", batonPopup);
		WebElement edit =  SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Edit");
		WebUtility.accessWebUtility().clickElement(edit);
//		for (WebElement wb1 : list1) {
//			if (null != null && wb1.getText().equals("Edit")) {
//				wb1.click();
//				TLM.accessTLM()
//						.addReport(" [ REPORT | Testcase ] : Clicking done on the " + wb1.getText().trim() + " .. ", 1);
//				break;
//			}
//		}
		list1.clear();
		batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		list1 = ElementParser.accessParser().getListOfElements("table", batonPopup);
		for (WebElement inner : list1) {
			if (inner.getText().equals("REPORT735")) {
				inner.click();
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked to open the report template dropdown ", 1);
				break;
			}
		}
		flag=0;
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		list1.clear();
		list1 = new ArrayList<WebElement>();
		
		//CHANGES MADE FROM TR TO TD . NOT USING ARIA LABEL
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 3
		for (WebElement elem : list1) {
			
			if (flag==0 && elem.getText().trim().equals("Auto QC Report") ) {
				TLM.accessTLM().addReport(
						" [ REPORT | POS_GUI_S0719] :Report Template " + elem.getText()
								+ " found",
						1, "EQ", 1, 1);
				flag++;

			}
			if (flag==1 && elem.getText().trim().equals("Eyeball QC Report") ) {
				TLM.accessTLM().addReport(
						" [ REPORT | POS_GUI_S0719] :Report Template  " + elem.getText()
								+ " found ",
						1, "EQ", 1, 1);
				flag++;
				break;

			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Reports Auto QC and EyeBall QC has been found in preferences", 1, "EQ",
				flag, 2);
		batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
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
								" [ REPORT | POS_GUI_S0734] :CLicked on the up icon for tab"+ list  +" to move the up ",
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
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0735.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("REPORT735");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		Browser.getBrowserInstance().delay(10);
	}
}