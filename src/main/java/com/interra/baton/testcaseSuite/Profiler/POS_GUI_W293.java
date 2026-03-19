package com.interra.baton.testcaseSuite.Profiler;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import javax.mail.Folder;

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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class POS_GUI_W293 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify with creating testplan through profile");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W293");
		attributeMap.put("SVN_REVISION", "92383");
	}
	public POS_GUI_W293(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W293", 1);
		/**
		 * Delete All Previous profiles.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Schedule file for Profiling. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		path = path+File.separator+"Baton Regression"+File.separator+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"StreamsForQualityChecks"+File.separator+"InternallyGenerated"+File.separator+"VideoQualityChecks"+File.separator+"Blockiness"+File.separator+"game_4k.m2v";
		parameters1.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> input = new  ArrayList<String>();
		input.add("game_4k.m2v");
		System.out.println("Will generate plan now!");
		TestplanNew.accessTestplanNew().generateProfiledTestPlan(input,"POS_GUI_W293");
		Browser.getBrowserInstance().delay(10);
		Testplan.accessTestplan().openTestplan("POS_GUI_W293");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().clickOnCheckName("PSE Video Flash");
		TestplanNew.accessTestplanNew().setCheckForFeature("Flashy Video");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		int flag = 0;
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("PSE Guidelines", 1);
		WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
		if(popup.findElements(By.xpath("//tr[contains(@aria-label,'ITU-R BT.1702 2018 (v1.0)') and @aria-selected='true']")).size()==1)
			flag=1;
		TLM.accessTLM().addReport("Verified the value ITU-R BT.1702 2018 (v1.0) selected by default in PSE Guidelines ", 1, "EQ", 1, flag);
		Folders.accessFolders().scheduleTaskWithCore(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Animax/TEST-ANIMAX.MXF",
				"AllFormatTestPlan", "High","2");
		/** Wait for completion of file. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W293", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_W293");
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
