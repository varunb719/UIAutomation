package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0148 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that 2 or more side cars(with same subtitle type) can be analyzed by applying a pattern in the test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0148");
		attributeMap.put("SVN_REVISION", "95052");
	}

	public TP_J_0148(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0148 .", 1);
		/**Delete all Tasks***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
		/***create a new directory**/
		String srcpath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+File.separator+"MP4Streams" +File.separator+"AM_trailer_low.mp4";
		String srtPath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression" + File.separator + "BatonQA" + File.separator +"StreamsforPriorityRegression" + File.separator + "Separate_Subtitles" + File.separator+ "7.5" + File.separator+ "BTN-34424_Subtitles" + File.separator+ "The.Big.Bang.Theory.S01E03.The.Fuzzy.Boots.Corollary.DVDRip.XviD-FoV.en_TP12.srt";
		String destfolderPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TP_J_148";
		File desDir = new File(destfolderPath);
		try{
			if (!desDir.exists()) {
				desDir.mkdir();
				} else{
					TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder already created.", 1);
				}
		}catch(Exception error ){
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder not created.", 1);
		}
		SuiteUtility.accessSuiteUtility().filecopy(srcpath, destfolderPath);
		SuiteUtility.accessSuiteUtility().filecopy(srtPath, destfolderPath);
		File oldFile = new File(destfolderPath  + File.separator + "AM_trailer_low.mp4");
		File newFile = new File(destfolderPath  + File.separator + "XYZ.mp4");// Rename file (or directory)
		try {
			boolean success = oldFile.renameTo(newFile);
			if (!success) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] :  File was not successfully renamed.", 1);
				}
		} catch(Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  File was not successfully renamed.", 1);
		}
		oldFile = new File(destfolderPath  + File.separator + "The.Big.Bang.Theory.S01E03.The.Fuzzy.Boots.Corollary.DVDRip.XviD-FoV.en_TP12.srt");
		newFile = new File(destfolderPath  + File.separator + "ABC.srt");// Rename file (or directory)
		try {
			boolean success = oldFile.renameTo(newFile);
			if (!success) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] :  File was not successfully renamed.", 1);
				}
		} catch(Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  File was not successfully renamed.", 1);
		}
		SuiteUtility.accessSuiteUtility().filecopy(srtPath, destfolderPath);
		oldFile = new File(destfolderPath  + File.separator + "The.Big.Bang.Theory.S01E03.The.Fuzzy.Boots.Corollary.DVDRip.XviD-FoV.en_TP12.srt");
		newFile = new File(destfolderPath  + File.separator + "XYZ.srt");// Rename file (or directory)
		try {
			boolean success = oldFile.renameTo(newFile);
			if (!success) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] :  File was not successfully renamed.", 1);
				}
		} catch(Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  File was not successfully renamed.", 1);
		}
		SuiteUtility.accessSuiteUtility().filecopy(srtPath, destfolderPath);
		oldFile = new File(destfolderPath  + File.separator + "The.Big.Bang.Theory.S01E03.The.Fuzzy.Boots.Corollary.DVDRip.XviD-FoV.en_TP12.srt");
		newFile = new File(destfolderPath  + File.separator + "ABC2.srt");// Rename file (or directory)
		try {
			boolean success = oldFile.renameTo(newFile);
			if (!success) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] :  File was not successfully renamed.", 1);
				}
		} catch(Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  File was not successfully renamed.", 1);
		}
		/**Now customize the all format test plan.***/
		/**Import test plan**/
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		/**Navigate to testPlan Settings.**/
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Data settings");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Analyze Sidecar Captions/Subtitles");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		/**Click on Checkbox after Override.***/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Analyze Sidecar Captions/Subtitles");
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
			if(!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox  ONCe AGAIN  .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		/***Send the keys***/
//		WebElement textbox = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Pattern");
//		if(textbox != null) {
//			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Input Element. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(textbox), 1);
//			Browser.getBrowserInstance().delay(3);
//			textbox.sendKeys("ABC.*.srt");
//			Browser.getBrowserInstance().delay(3);
//		}
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj())) {
			if (null != elem.getAttribute("id")
					&& elem.getAttribute("id").contains("AnalyzeSubtitlesWithMedia_Pattern")) {
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().contains("input") && ele.getAttribute("name").contains("Pattern")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Pattern input textbox element found. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
						ele.sendKeys("ABC.*.srt");
						Browser.getBrowserInstance().delay(2);
						break outer;
					}
				}
			}
		}
		/***Click on Save changes**/
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(3);
		/***Schedule a file***/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(destfolderPath  + File.separator + "XYZ.mp4");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(3);
		String parentwindow = objBrowser.getDriverInstance().getWindowHandle();
		/**Open Verification Report***/
		VerificationReport.accessVerificationReport().openVRInNewWindow("XYZ.mp4");
		/**Navigate to other window**/
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		Set<String> srtSet = new HashSet<String>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj())) {
			if(elem.getText().trim().contains("SRT Subtitle (ID=") && elem.isDisplayed()) {
				srtSet.add(elem.getText().trim());
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Two Subtitles files are present. ", 1, "EQ", srtSet.size(), 2);
		/***Close VR**/
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(destfolderPath);
		if(desDir.exists()){
			desDir.delete();
		}
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0148 .", 1);
		/**Delete all Tasks***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
		/***Delete and import the All Format Test Plan****/
		/**Import test plan**/
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
	}
}
