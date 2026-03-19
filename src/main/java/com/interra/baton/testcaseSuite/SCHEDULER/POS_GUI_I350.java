package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
public class POS_GUI_I350 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that shortcuts can be scheduled manually if shortcut and original file are both placed at different UNC locations");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I350");
		attributeMap.put("SVN_REVISION", "95072");
	}
	public POS_GUI_I350(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws IOException
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws IOException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I350", 1);
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		TreeMap<String, String> map = new TreeMap<String, String>();
		String SancontentLocArr =SuiteUtility.accessSuiteUtility().getDSANaddress();
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", SancontentLocArr);
		if (ContentLoc.accessContentLoc().isContentLocationExists(SancontentLocArr, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath().replace("/","\\") +  "batonDump"
				         + File.separator + "ShortCutsFile" + File.separator + "Err_Omkara - Shortcut.lnk";
		Folders.accessFolders().scheduleTask(Path,"AllFormatTestPlan" ,"Normal");
//		Object TaskReport = null;
//		XmlRpcClient AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector verifyFileParams = new Vector();
//		verifyFileParams.addElement("AllFormatTestPlan");
//		verifyFileParams.addElement("");
//		verifyFileParams.addElement("Normal");
//		verifyFileParams.addElement(Path);
//		/*******************************************************************/
//		try {
//			TaskReport = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
//		} catch (Exception e2) {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
//					1);
//			return;
//		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		int result = getScheduledTask("Err_Omkara.mp3");
		TLM.accessTLM().addReport("Original file is being scheduled", 1, "EQ", result, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_I350", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		String[] contentLocArr = {"D:"+ File.separator+" on " + hostname};
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
	
	public int getScheduledTask(String task) {
		String Xpath = "//a[text()='"+task+"']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		if(ele.isDisplayed())
			return 1;
		else return 0;
	}
}
