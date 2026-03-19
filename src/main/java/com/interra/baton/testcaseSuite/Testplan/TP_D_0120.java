package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import java.util.Vector;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0120 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that in getting started page when we click on the testplans of tag 'Netflix_Compliant' then in all of them the description should have value v9.1");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0120");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public TP_D_0120(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0120", 1);
		/** Click on 'Getting Started tab' */
		WebElement wb = TestplanOR.getElement("BTN_GETTING_STARTED");
		TLM.accessTLM().addReport("Clicking on Getting Started Page ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/***  Clicking on Install Test Plan Tab  ***/
		wb = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='Add Test Plans*']"));
		TLM.accessTLM().addReport("Clicking on Install Test Plan* Tab", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/** click on Built In Test Plan */
		wb = TestplanOR.getElement("BUILT_IN_BUTTON");
		TLM.accessTLM().addReport("Clicking on Install Built in Test Plans TAB ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/** hover over standard tag and select 'Netflix_Compliant' */
		WebElement form = ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj();
		outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("span", form)) {
			if (elename.getText().trim().equals("Standards")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elename).perform();
				Browser.getBrowserInstance().delay(5);
				WebElement elem = ElementParser.accessParser().processElementAsForm("STANDARD_TAGS").getElementObj();
				for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
					if (eleinner.getText().trim().equals("Netflix_Compliant")) {
						TLM.accessTLM().addReport("Report| Testcase]: Testplan template Cable Labs is displayed", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		/** select 50 from the dropDown to see all template */
		TLM.accessTLM().addReport("Clicking on 50 rows per page", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("50rowsperpage")), 1);
		/** click on each template and observe description */
		String xpath = "//td[@role='gridcell']//descendant::input[@type='checkbox']";
		List<WebElement> listofcheckBox = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath));
		int size = listofcheckBox.size();
		int count =0;
		for(WebElement netflixCheckBox:listofcheckBox){
			WebUtility.accessWebUtility().clickElement(netflixCheckBox);
			Browser.getBrowserInstance().delay(2);
			WebElement elemText = SuiteUtility.accessSuiteUtility().getDivElement("templateDescription");
			
			if(elemText.getText().contains("Netflix's Non-Branded Content v9.2 specification")){
				count++;
			}
		
		}
		System.out.println(size);
		System.out.println(count);
		TLM.accessTLM().addReport("Report| Testcase]: 'Netflix's Licensed Content v9.2 specification' is displayed in each Template", 1, "EQ",
				size==count ? 1 : 0, 1);
		/** double click on Template check box */
		WebElement checkBox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Template");
		SuiteUtility.accessSuiteUtility().setCheckBox(checkBox, 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(checkBox, 0);
		/** Create three Testplan using netflix template */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Netflix IMF 2K SDR 422 50FPS"), 1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Netflix-Alternate-Language-Audio-nonQT"), 1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Netflix-Quicktime-HD-Interlaced"), 1);
		Browser.getBrowserInstance().delay(2);
		/** click on finish button */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Finish");
		/** validate all TestPlan created or not */
		ArrayList<String> array = new ArrayList<String>();
		array.add("Netflix IMF 2K SDR 422 50FPS");
		array.add("Netflix-Alternate-Language-Audio-nonQT");
		array.add("Netflix-Quicktime-HD-Interlaced");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All Test plan found", 1, "EQ",
				Testplan.accessTestplan().isTestplanExists(array) ? 1 : 0, 1);
	
		/** now Schedule file from 'Netflix IMF 2K SDR' TestPlan */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/IMF/PKL_472d18cd-3db1-40e6-ae08-7102ca4fecb3.xml"; 

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Netflix IMF 2K SDR 422 50FPS");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from 'Netflix IMF 2K SDR' TestPlan." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		verifyFileParams.clear();
		/** Schedule file from 'Netflix-Alternate-Language-Audio-nonQT TestPlan' */
		String FilePathofmosaique2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/TS/Node Specific/mosaique2_sortieMosaique.dts";
		verifyFileParams.addElement("Netflix-Alternate-Language-Audio-nonQT");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePathofmosaique2);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from 'Netflix-Alternate-Language-Audio-nonQT' TestPlan ." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		verifyFileParams.clear();
		/** Schedule file from 'Netflix-Quicktime-HD-Interlaced' TestPlan */
		String FilePathof0_200804039522 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/MP4/Node Specific/0_200804039522.mov";
		verifyFileParams.addElement("Netflix-Quicktime-HD-Interlaced");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePathof0_200804039522);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from 'Netflix-Alternate-Language-Audio-nonQT' TestPlan ." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** validate all file all three file get schedule properly */
		Navigator.navigateTo("Tasks");
		int file1 = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Fox_Logo_IMF_Test_Standard_Stereo");
		TLM.accessTLM().addReport("[Report : Test] :PKL_472d18cd-3db1-40e6-ae08-7102ca4fecb3.xml file is scheduled successfully",1, "EQ",file1 ,1);
		int file2 = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("mosaique2_sortieMosaique.dts");
		TLM.accessTLM().addReport("[Report : Test] :mosaique2_sortieMosaique.dts file is scheduled successfully",1, "EQ",file2 ,1);
		int file3 = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("0_200804039522.mov");
		TLM.accessTLM().addReport("[Report : Test] :0_200804039522.mov file is scheduled successfully",1, "EQ",file3 ,1);
		
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0120 ..... ", 1);
		
		/** Delete TestPlan */
	    Testplan.accessTestplan().RemoveTestPlanUsingAPI("Netflix IMF 2K SDR");
	    Testplan.accessTestplan().RemoveTestPlanUsingAPI("Netflix-Alternate-Language-Audio-nonQT");
	    Testplan.accessTestplan().RemoveTestPlanUsingAPI("Netflix-Quicktime-HD-Interlaced");

		/** Delete Task. */
	    SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
