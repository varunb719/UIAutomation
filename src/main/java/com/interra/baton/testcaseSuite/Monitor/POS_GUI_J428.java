package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J428 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on comparing the verification reports user is able to show new tab as Scene change."
				+ "Verify that on comparing the profile reports user is able to show new tab as Scene change.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J428, POS_GUI_J429");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J428(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J428.", 1);

		/*** Goto Planner and create a new testplan and enable check 'Shot transition' and schedule the given 2 files. ***/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().importTestplan("VR_C_0271_Shot_Transition.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}

		String Path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\BatonQA\\StreamsforPriorityRegression\\PackageFormat\\ISMC\\BigBuckBunny_688.ismv";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_0271_Shot_Transition");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		String Path2 = SuiteUtility.accessSuiteUtility().get88Location() +"\\BatonQA\\Test\\Important_Data_To_Preserve\\8.2_Streams\\BTN-40340\\test_400KBPS.flv";
		verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_0271_Shot_Transition");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path2);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/*** Now, goto Task page and selectboth files after verification is completed and click on Compare Reports tab. ***/
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("File");

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Compare");

		SuiteUtility.accessSuiteUtility().getAnchorTag("compareReportText").click();

		Set<String> previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandles();
		for(String str: previous){
			if(!str.equals(previous)){
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}

		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		TLM.accessTLM().addReport("[REPORT | executeTestcase] :  Scene change tab has been added on Comparison page.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Scene Change")==1?1:0, 1);
		
		Browser.getBrowserInstance().delay(1);

		/*** Click on Scene change tab and again click on Compare scene changes. ***/
		List<WebElement> elm = SuiteUtility.accessSuiteUtility().getlinkText("Compare Scene Changes");
		for(WebElement cmp :elm){
			if(cmp.isDisplayed())
				cmp.click();
		}
		
		int flag = 0;
		
		WebElement Center  = CommonUtility.getElement("CENTER_FORM");

		List<WebElement> elem = Center.findElements(By.xpath(".//*"));
		for(WebElement elm1 : elem){
			if(elm1.isDisplayed() && (elm1.getText().equals("Timeline") || elm1.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Toggle side bars")) || elm1.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Switch tasks")))){
				flag++;
				System.out.println(elm1.getText());
			}
		}

		TLM.accessTLM().addReport("[REPORT | executeTestcase] :  There will be right and left sidebars, timeline, toogle side bars, "
				+ "switch tasks options should be available on Scene change page.", 1, "EQ",
				flag>=3 ?1:0, 1);

		/*** Click on right side bar. ***/
		WebElement status = SuiteUtility.accessSuiteUtility().getDivElement("status");
		System.out.println(status.getText());
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("Mismatch"));

		TLM.accessTLM().addReport("[REPORT | executeTestcase] :  The difference in scene will reflect on page and if there is diff in right "
				+ "scene the it will show as Only in right and if there is not mismatch in scene change then it will reflect as No mismatch found.", 1, "EQ",
				status.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Mismatch"))?1:0, 1);

		/*** Click on Timeline at any timecode.  ***/
//		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//img[@data-dojo-attach-point='nextImg']")).click();
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='nextImg']")).click();

		WebElement Timecode = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='header']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Scene change at particular timecode will reflect on page.", 1, "EQ",
				Timecode.getText().equals("00:00:05:14")?1:0, 1);
		System.out.println(Timecode.getText());

		Browser.getBrowserInstance().getDriverInstance().close();

		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandles();
		for(String str: previous){
			if(!str.equals(previous)){
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}

		/* POS_GUI_J429 starts here */

		/*** Profile the given 2 files. ***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path1);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}

		parameters = new Vector();
		parameters.addElement(Path2);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		Profiler.accessProfiler().waitForTaskFinished();

		/*** Now, goto Profile page and selectboth files after verification is completed and click on Compare Reports tab. ***/
		Profiler.accessProfiler().gotoProfiler();

		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("File");

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Compare");

		SuiteUtility.accessSuiteUtility().getAnchorTag("compareReportText").click();

		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandles();
		for(String str: previous){
			if(!str.equals(previous)){
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}

		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		/*** Click on Scene change tab and observe. ***/

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Scene Change");

		WebElement txt = SuiteUtility.accessSuiteUtility().getDivElement("noInfoPresent");

		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Scene Change data is available in both streams for Scene Change Comparison.", 1, "EQ",
				txt.getText().equals(SuiteUtility.accessSuiteUtility().getValue("No Scene Change data is available in both streams for Scene Change Comparison."))?1:0, 1);

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J428", 1);

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();

		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TestPlanAutomation", null);
	}

}
