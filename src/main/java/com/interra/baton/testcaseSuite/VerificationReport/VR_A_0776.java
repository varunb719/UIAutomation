package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0776 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if user profile a file the then instaed of Bits per pixel in Video descriptionBit Depth should be logged.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0776"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0776 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0776.", 1);
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+ "/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/Cartoon_GXF.gxf" ,new String []{"ALL"});
		/************* Profile a file. *******************/
		Profiler.accessProfiler().waitForTaskFinished();
		/************* Opening VR in new tab. *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Cartoon_GXF.gxf");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		WebElement expand = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='CFExpandAll']"));
		TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR",1,"EQ",
				WebUtility.accessWebUtility().clickElement(expand) == 1 ? 1 : 0, 1);
		
		Browser.getBrowserInstance().delay(1);
		int flag=0;
		WebElement luma=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Bit Depth']//following::td//tr[1]"));
		WebElement chroma=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Bit Depth']//following::td//tr[2]"));
		if(luma.isDisplayed() && chroma.isDisplayed()){
			flag=1;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Bit depth is dispalyed in Info with Luma bit depth and Chroma bit depth Info.",1,"EQ",flag, 1);
		/************* Closing VR tab *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0776.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
