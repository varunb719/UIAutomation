package com.interra.baton.testcaseSuite.Profiler;
import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W292 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that file shortcuts can be Profiled");
		attributeMap.put("JIRA_ID", "BTN-31749");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W292");
		attributeMap.put("SVN_REVISION", "95138");
	}

	public POS_GUI_W292(Browser browser) {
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
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W292", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/*** Register a shared Location ***/
		TreeMap<String, String> map = new TreeMap<String, String>();
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		boolean cl_exists = ContentLoc.accessContentLoc().isContentLocationExists(Path, 1);
		if(!cl_exists) {
		map.put("Location *", Path);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
		}

		/*** Copy shortcut file from local to Shared  the shortcut file is being created from SAS storage***/
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "ShortCutsFile" + File.separator + "Err_Omkara - Shortcut.lnk";
		String path1 = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_W292");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath, path1);
		
		/*** Profile file ***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(path1+File.separator+"Err_Omkara - Shortcut.lnk");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Navigator.navigateTo("Profiles");
		
		int res = getprofiledTask("Err_Omkara.mp3");
		TLM.accessTLM().addReport("[ POS_GUI_W292 ] : Original file is being profiled instead of ShortCut", 1, "EQ", res, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W292", 1);
		/** Delete Task. **/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		String path1 = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_W292");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path1);
	}
	public int getprofiledTask(String task) {
		int flag = 0;
		String Xpath = "//a[text()='"+task+"']";
		WebElement  ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		if(ele.isDisplayed()) {
			flag = 1;
		}
		return flag;
	}
}