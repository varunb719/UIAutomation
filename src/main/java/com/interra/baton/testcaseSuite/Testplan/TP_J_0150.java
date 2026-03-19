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

public class TP_J_0150 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that n no. Of sidecars can be analysed based on the regular expression provided in the test plan, if Partial Verification is applied");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0150");
		attributeMap.put("SVN_REVISION", "95134");
	}

	public TP_J_0150(Browser browser) {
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
		TLM.accessTLM().addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0150 .", 1);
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
		String destfolderPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TP_J_150";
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
		File newFile = new File(destfolderPath  + File.separator + "ABC.mp4");// Rename file (or directory)
		try {
			boolean success = oldFile.renameTo(newFile);
			if (!success) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] :  File was not successfully renamed.", 1);
				}
		} catch(Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  File was not successfully renamed.", 1);
		}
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
		/***Click on Save changes**/
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(3);
		/**Click on Common Settings**/
		for (WebElement Name : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (Name.getText().equals("Data settings")) {
				Name.click();
			}
			if (Name.getText().equals("Common settings")) {
				Name.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**Click on Checkbox after Override.***/
		chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
			if(!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox  ONCE AGAIN  .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("id") && elem.getAttribute("id").trim().equals("partialVerification")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on partial verification checkbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				if(!elem.isSelected()) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on partial verification checkbox ONCE AGAIN . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
				}
			}
		}
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj())) {
			if (elem.getAttribute("dojoattachpoint")!=null && elem.getAttribute("dojoattachpoint").equals("partialVerificationInput") ){
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if(ele.getTagName().equals("td") && ele.getText().contains("Start Time")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Start time element found. ", 1);
						WebElement parent_tr = ElementParser.accessParser().getParentElement(ele);
						for(WebElement el : ElementParser.accessParser().getListOfDescendantElements(parent_tr)) {
							if(el.getTagName().equals("input") && el.getAttribute("class").contains("dijitReset dijitInputInner")) {
								TLM.accessTLM().addReport("[REPORT | executeTestcase] : Input Element found. ", 1);
								el.click();
								el.clear();
								Browser.getBrowserInstance().delay(2);
								el.sendKeys("10");
								Browser.getBrowserInstance().delay(2);
								break outer;
							}
						}
					}
				}
			}
		}
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj())) {
			if (elem.getAttribute("dojoattachpoint")!=null && elem.getAttribute("dojoattachpoint").equals("partialVerificationInput") ){
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if(ele.getTagName().equals("td") && ele.getText().contains("End Time")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : End time element found. ", 1);
						WebElement parent_tr = ElementParser.accessParser().getParentElement(ele);
						for(WebElement el : ElementParser.accessParser().getListOfDescendantElements(parent_tr)) {
							if(el.getTagName().equals("input") && el.getAttribute("class").contains("dijitReset dijitInputInner")) {
								TLM.accessTLM().addReport("[REPORT | executeTestcase] : Input Element found. ", 1);
								el.click();
								el.clear();
								Browser.getBrowserInstance().delay(2);
								el.sendKeys("20");
								Browser.getBrowserInstance().delay(2);
								break outer;
							}
						}
					}
				}
			}
		}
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
		verifyFileParams.addElement(destfolderPath  + File.separator + "ABC.mp4");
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
		VerificationReport.accessVerificationReport().openVRInNewWindow("ABC.mp4");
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0150 .", 1);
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
