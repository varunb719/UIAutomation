package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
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

public class VR_A_0727 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_A_0727 : Verify that Baton saved the PDF report of unicoded profiled  stream by its name.>" +
				"<VR_A_0730 : Verify that Baton saved the PDF report of unicoded profiled stream by its name if the streams are scheduled in latest version.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0727, VR_A_0730");
		attributeMap.put("SVN_REVISION", "92609");
	}

	public VR_A_0727(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0727", 1);
	//	String dlocation = "C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+ File.separator +"Downloads"+File.separator+"TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String srcPath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+"TestStreams"+ File.separator +"MXF"+File.separator+"10 minutes.mxf";
		String Path =SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/結果結果.mxf";
		String destPath= SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+"WatchDump";
		SuiteUtility.accessSuiteUtility().filecopy(srcPath, destPath);
		Browser.getBrowserInstance().delay(60);
		File f1 = new File(destPath+File.separator+"10 minutes.mxf");
		File f2 = new File(destPath+File.separator+"結果結果.mxf");
		boolean b = f1.renameTo(f2);
		if(b==true) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is renamed successfully.", 1);
		}
		/**
		 * Delete all tasks present initially.
		 */
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Schedule a File (Without use of API as name of file is in Unicode.).
		 */
		Folders.accessFolders().profileTask(Path,new String[] { "ALL" });
		/**
		 * Wait for task to be finished.
		 */
		Profiler.accessProfiler().waitForTaskFinished();
		/**
		 * Open VR.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		VerificationReport.accessVerificationReport().openVRInNewWindow("結果結果.mxf");
		/**
		 * Navigate to Verification Report Tab.
		 */
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on PDF Icon.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("exportReportBtn") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("exportReporticon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**
		 * Click on PDF in the dropdown.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("PDF Report"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF REPORT option in dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(20);
				break;
			}
		}
		/**
		 * Check for the downloaded report in TP_Exports Folder in Downloads.
		 */
		String downloadname = null;
		File dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getName();
			System.out.println("Name of file obtained is : "+downloadname.toString());
		}
		if(downloadname != null && downloadname.contains("結果結果") && downloadname.contains("結果結果_mxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF Report contains Stream name and Stream extension. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF Report contains Stream name and Stream extension. ", 1, "EQ", 0, 1);
		}
		/**
		 * Delete the copied file.
		 */
		File file = new File(destPath+File.separator+"結果結果.mxf");
		if(file.delete()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Unicode File is deleted. ", 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0727.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	}
}
