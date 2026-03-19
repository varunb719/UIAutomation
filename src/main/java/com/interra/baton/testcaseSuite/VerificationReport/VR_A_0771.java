package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0771 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Bits per pixel in Video description is changed to Bit depth in VR.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0771"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0771 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0771.", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan","VR_A_0771");
		Testplan.accessTestplan().openTestplan("VR_A_0771");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("Bit Depth", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		int flag = 0;

		WebElement luma = TestplanOR.getDisplayedElement("Luma_Bit_Depth");
		WebElement chroma = TestplanOR.getDisplayedElement("Chroma_Bit_Depth");
		if(luma.isDisplayed() && chroma.isDisplayed()){
			flag = 1;
			SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Luma Bit Depth", 1);
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("is");
			SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Chroma Bit Depth", 1);
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("is");
			
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Bit depth is displayed with sub check names as Luma Bit Depth and Chroma bit depth.",1,"EQ",flag, 1);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+ "/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/Cartoon_GXF.gxf";
		/************* Schedule a file *******************/
		Folders.accessFolders().scheduleTask(path,"VR_A_0771","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/************* Opening VR tab *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Cartoon_GXF.gxf");
		
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		WebElement expand = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='CFExpandAll']"));
		TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR",1,"EQ",
				WebUtility.accessWebUtility().clickElement(expand) == 1 ? 1 : 0, 1);

		int flag_info =0;
		Browser.getBrowserInstance().delay(3);
		WebElement bit_depth=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Bit Depth']"));
		if(bit_depth.isDisplayed()){
			flag_info=1;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Bit depth is dispalyed in Info.",1,"EQ",flag_info, 1);
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int flag_err = 0;
		Browser.getBrowserInstance().delay(3);
		WebElement lum=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Luma Bit Depth')]"));
		WebElement chrom=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Chroma Bit Depth')]"));
		if(lum.isDisplayed() && chrom.isDisplayed()){
			flag_err=1;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Luma bit depth and Chroma bit depth is reported in error.",1,"EQ",flag_err, 1);
		
		/************* Closing VR tab *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0771.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_A_0771");
	}
}
