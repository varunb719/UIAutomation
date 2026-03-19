package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_A_0395 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to profile Subtitles in Teletext PAL stream and create a testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0395");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0395 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0395.",1);
		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		
		 
	//	Folders.accessFolders().profileTask(Path + "/MXFStreams/MediaSet/Test Baton VSS.mxf",new String []{"ALL"});
		RestApiCaller.accessRestApiCaller().createProfiles(Path + "/MXFStreams/MediaSet/Test Baton VSS.mxf", null);
		Profiler.accessProfiler().waitForTaskFinishedusingAPI();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Test Baton VSS.mxf");
		Browser.getBrowserInstance().delay(3);
		/** Click on info Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		/** Click on expend all button. **/
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){
				TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
				}
			}
		/** Get PCR Duration Value. **/
		int flag = 0;
		int FileResult = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
			System.out.println("elem : " + elem.getText());
			if(flag == 1){
					if(elem.getText().trim().contains("Not Present")){
						FileResult = 1;
						break;
					}
				}else{
					if(elem.getText().trim().equals("Subtitles in Teletext PAL")){
						flag = 1;
					}
				}
		}
		TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : In info tab Subtitles in Teletext PAL = Not Present should be displayed",1,"EQ",
				flag, 1);
		Browser.getBrowserInstance().delay(5);
		this.objBrowser.objTLM.addReport("ALB [Profiler :: generateTestPlanInVR ] : Clicked on Configure button.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("VR_CONFIGURE_BUTTON")));
		Browser.getBrowserInstance().delay(6);
		this.objBrowser.objTLM.addReport("ALB [Profiler :: generateTestPlanInVR ] : Clicked on Generate Test Plan button.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_TESTPLAN")));
		Browser.getBrowserInstance().delay(3);
		WebElement wb1 = SuiteUtility.accessSuiteUtility().getBatonPopup("Generate Test Plan");
		this.objBrowser.objTLM.addReport("ALB [Profiler :: generateTestPlanInVR ] : Enter testplan name.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().setElementText(CommonUtility.getDisplayedElement("VR_ENTER_TESTPLAN_POPUP"),"TP_A_0395"));
		Browser.getBrowserInstance().delay(15);
		WebElement element = wb1.findElement(By.xpath("//*[text()='Generate']"));
		JavascriptExecutor ex=(JavascriptExecutor)Browser.getBrowserInstance().getDriverInstance();
		ex.executeScript("arguments[0].click()", element);
		//WebUtility.accessWebUtility().selectFormButton(wb1, "Generate");
		Browser.getBrowserInstance().delay(10);
		/************* Close VR of file. *******************/
	   VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	   Navigator.navigateTo("PLANNER");
		/************* Open TestPlan. *******************/
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().openTestplan("TP_A_0395");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading()	;
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Video");
		
		/********Verify New Eye Ball QC check added ***********/
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Subtitles in Teletext PAL");
		HashMap<String, HashMap<String, String>> data1 = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data1, 1);
		/********** Validate The log and checks. *************/
		if (data1.get("Subtitles in Teletext PAL").get("Check").equals("OFF") && data1.get("Subtitles in Teletext PAL").get("Log").equals("OFF")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Subtitles in Teletext PAL both log and check is disable", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Subtitles in Teletext PAL both log and check is disable ", 1, "EQ", 0, 1);
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for TP_A_0395.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0395");
		Folders.accessFolders().addPatternExtension("xml", "Extension");
		}

}
