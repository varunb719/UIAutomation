package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0020 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify the values available for Edit channel Map  for 'Define new logical program with' for 8 channels...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_J_0020");
		attributeMap.put("SVN_REVISION", "67650");
	}

	public TP_J_0020(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0020 뮻호뮻호..... ", 1);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Navigator.navigateTo("Verification Settings");
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("Audio settings")) {
				Name.click();
				break;
			}
		}
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();
		WebElement Tableregion = null;
		Table objTable = null;
		List<WebElement> Divlist = ElementParser.accessParser().getListOfElements("div", wb);
		for (WebElement div : Divlist) {
			if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")) {
				if (div.isDisplayed()) {
					Tableregion = div;
					break;
				}
			}
		}
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table", Tableregion)) {
			try {
				objTable = new Table(elem);
				break;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		int Row = objTable.getRowCount();
		int Col = objTable.getColCountOfRow(Row - 1);
		for (int row = 0; row < Row; row++) {
			if (objTable.getCellInstance(row, 0).getText() != null
					&& objTable.getCellInstance(row, 0).getText().equals("Audio Program Configuration")) {
				List<WebElement> list = new ArrayList<WebElement>();
				list = ElementParser.accessParser().getListOfElements("span", objTable.getCellInstance(row, 1));
				for (WebElement e : list) {
					if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(
								" [ REPORT | TP_J_0500] :Clicking on dropdown button  for Define track layout for", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
				}
				// step 2 :Click on drop down menu for �Define track layout :�
				// for Audio Program Configuration
				ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
				for (WebElement elem1 : list1) {
					// step 3 :Select "8" from drop down menu and click on �+�
					// button.
					if (elem1.getText().trim().equals("8")) {
						TLM.accessTLM().addReport(
								" [ REPORT | TP_J_0500] :Clicking on Define track layout for  " + elem1.getText(), 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
					}
				}
				for (WebElement e : list) {
					// Click on + button
					try {
						if (e.getAttribute("role") != null) {
						}
						if (e.getAttribute("role") != null && e.getAttribute("role").equals("presentation")) {
							TLM.accessTLM().addReport(
									" [ REPORT | TP_J_0500] :Clicking on + icon for  Define track layout for", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e2) {
					}
				}
				elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				wb = elementparser1.getElementObj();
				List<WebElement> list3 = new ArrayList<WebElement>();
				list3 = ElementParser.accessParser().getListOfElements("span", objTable.getCellInstance(row, 1));
				for (WebElement e : list3) {
					if (e.getAttribute("role") != null) {
						e.getAttribute("role");
					}
					if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(
								" [ REPORT | TP_J_0500] :Clicking on drop down icon for  Define new logical track", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
				}
				ElementParser DropDown1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				List<WebElement> list4 = new ArrayList<WebElement>();
				list4 = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
				for (WebElement elem1 : list4) {
					// Step 4 : Select 84" in "Define new logical track with: ".
					if (elem1.getText().trim().equals("8")) {
						TLM.accessTLM().addReport(
								" [ REPORT | TP_J_0500] :Clicking on Define new logical track" + elem1.getText(), 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
						break;
					}
				}
				for (WebElement e : list3) {
					// Click on + button
					try {
						if (e.getAttribute("role") != null) {
						}
						if (e.getAttribute("role") != null && e.getAttribute("role").equals("presentation")
								&& !e.getText().equals("Remove configuration")) {
							TLM.accessTLM().addReport(
									" [ REPORT | TP_J_0500] :Clicking on + icon for  Define new logical track", 1,
									"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e2) {
					}
				}
				elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				wb = elementparser1.getElementObj();
				List<WebElement> list5 = new ArrayList<WebElement>();
				list5 = ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(row, 1));
				for (WebElement e : list5) {
					System.out.println(e.getText());
					if (e.getText().equals("L,R,C,LFE,SL,SR,BL,BR")) {
						TLM.accessTLM().addReport(
								" [ REPORT | MESS ] : Clicking on " + e.getText()
										+ " appear for Audio Program Configuration present in Global Settings.",
								1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
				}
				WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				List<WebElement> List = ElementParser.accessParser().getListOfElements("input", webelementpop);
				for (WebElement elm : List) {
					if (elm.getAttribute("value") != null
							&& elm.getAttribute("value").equals("L,R,C,LFE,BL,BR,LC,RC")) {
						TLM.accessTLM().addReport(
								" [ REPORT | MESS ] : Clicking on " + elm.getAttribute("value")
										+ " from Edit channel map .",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elm) == 1 ? 1 : 0, 1);
						break;
					}
				}
				List<WebElement> ChangeList = ElementParser.accessParser().getListOfElements("span", webelementpop);
				for (WebElement elm : ChangeList) {
					if (elm.getText() != null && elm.getText().equals("Change")) {
						TLM.accessTLM().addReport(" [ REPORT | MESS ] : Clicking on Change button.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elm) == 1 ? 1 : 0, 1);
						break;
					}
				}

			}
		}
		//end of changes
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (Elem.getText().equals("Save")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0020] :Click on save button ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/* Import testplan */
//		this.Importingtestplan();
		Testplan.accessTestplan().importTestplan("TP_J_0020.xml");
			
		/** 2.Schedule any video stream containing some errors */
		 Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/Disney_Israel/GLC- DCOM_YES VOD_NXT_4X3MTVS.mxf","TP_J_0020","null");
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 try {
			Thread.sleep(4000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("GLC- DCOM_YES VOD_NXT_4X3MTVS.mxf");
		/**
		 * 3.After stream is scheduled successfully,open its Verification
		 * Report.
		 */
//		TLM.accessTLM().addReport(" [ REPORT | TP_J_0020] :Errors related only to audio description are being displayed in audio node",1, "EQ", 1, 1);
//		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
//		WebElement tab = tabparser.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tab)) {
//			if (elem.getText() != null && elem.getText().equals("AES3 Audio")) {
//				elem.click();
//				TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> Data = VerificationReport
//						.accessVerificationReport().specficNodeInfo("GLC- DCOM_YES VOD_NXT_4X3MTVS.mxf");
//				if (Data != null) {
//					System.out.println(Data);
//				}
//			}
//		}
//		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		
		
		//verification added for applied channel configuration
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		TestplanOR.getElement("EXPAND_ALL");
		for(WebElement e: Browser.getBrowserInstance().getDriverInstance().findElements(TestplanOR.locator1))
		{
			if(e.isDisplayed())
			{	WebUtilityNew.accessWebUtilityNew().clickElement(e);
			break;
			}
		}
		
	WebElement elem = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY1").getElementObj(); 
	flag=0;
	System.out.println(elem.getText());
	if(elem.getText().contains("L, R, C, LFE, BL, BR, LC, RC"))
		flag =1;
	
	TLM.accessTLM().addReport(" [ REPORT | TP_J_0020] :Channel configuration verified as L, R, C, LFE, BL, BR, LC, RC ",1, "EQ", flag, 1);
	}
	
	

	public String readFile(String file) {
		File fileHandle = new File(file);
		Scanner scanner = null;
		String data = "";
		try {
			scanner = new Scanner(fileHandle);
			while (scanner.hasNext()) {
				data = data + scanner.nextLine().trim();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return data;

	}

	public void Importingtestplan() throws XmlRpcException {
		// Copy any built in testplan
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0020");
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		if (Testplan.accessTestplan().isTestplanExists("Global Test Plan") == false) {
//			String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/batonDump/TestPlan/DefaultTestPlan";
//			String Testplan = "Global Test Plan.xml"; // Video Test Plan.xml
//			// File file1 = new File(Path);
//			Vector importtestplan = new Vector();
//			String testdata = readFile(Path + "/" + Testplan);
//			Object object1 = null;
//			try {
//				importtestplan.addElement(testdata);
//				object1 = AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
//				if (object1.toString().contains("True")) {
//					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get imported.", 1, "EQ", 1, 1);
//				} else {
//					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get imported.", 1, "EQ", 0, 1);
//				}
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			importtestplan.clear();
//		}
//		Object object = null;
//		Vector para = new Vector();
//		para.addElement("Global Test Plan");
//		para.addElement("TP_J_0020");
//		try {
//			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
//			if (object.toString().equals("true")) {
//				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.", 1, "EQ", 1, 1);
//			} else {
//				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.", 1, "EQ", 0, 1);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		Browser.getBrowserInstance().delay(5);
//		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Enable log for all Auto QC features");
		array.add("Enable check for all Auto QC features");
		Testplan.accessTestplan().selectTestplanAction("TP_J_0020", array, 1);
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		 
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0020 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0020");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("Audio settings")) {
				Name.click();
				break;
			}
		}
		int flag = 0;
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		wb = elementparser1.getElementObj();
		for(WebElement e :  ElementParser.accessParser().getListOfElements("span", wb)){
					try {
//						System.out.println(e.getAttribute("class"));
//						System.out.println(e.getText());
						if (e.getAttribute("class") != null && e.getAttribute("class").equals("dijitReset dijitInline dijitButtonText")
								&& e.getText() !=null &&  e.getText().equals("Remove configuration")) {
							TLM.accessTLM().addReport(" [ REPORT | TP_J_0510] :Clicking on Remove configuration ", 1,
									"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							break;
						}
						
					} catch (Exception e2) {
					}
				}
			
		
		ElementParser elementparser2 = ElementParser.accessParser()
				.processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		WebElement wb1 = elementparser2.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("div", wb1)) {
			try {
				if (e.getAttribute("data-dojo-attach-point") != null
						&& e.getAttribute("data-dojo-attach-point").equals("save")) {
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0510] :Clicking on Save Button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
					break;
				}
			} catch (Exception e2) {
			}
		}
	}
}
