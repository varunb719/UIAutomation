package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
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

public class TP_J_0152 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a text box for Pattern has been added for 'Analyze Sidecar Captions/Subtitles' setting on 'Global settings' page as well, and is working properly");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0152");
		attributeMap.put("SVN_REVISION", "95134");
	}

	public TP_J_0152(Browser browser) {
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
		TLM.accessTLM().addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0152 .", 1);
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
		String destfolderPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TP_J_152";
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
			//Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
				TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
				TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
				WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
				WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
				WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
				WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
				DescriptionValues.put("Name:", "TP_J_0152");
				DescriptionValues.put("Summary:", "Test Plan From Scratch");
				DescriptionValues.put("Description:", "Test Plan Description");
				WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
				WorkflowstageAndDescription.put("Description", DescriptionValues);
				TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
				ArrayList<String> arr1 = new ArrayList<String>();
				ArrayList<String> arr2 = new ArrayList<String>();
				ArrayList<String> arr3 = new ArrayList<String>();
				ArrayList<String> arr4 = new ArrayList<String>();
				ArrayList<String> arr5 = new ArrayList<String>();
				arr1.add("Containers");
				arr2.add("Elementary Video Formats");
				arr3.add("Elementary Audio Formats");
				ElementeryFormats.put("Containers",arr1);
				ElementeryFormats.put("Elementary Video Formats",arr2);
				ElementeryFormats.put("Elementary Audio Formats",arr3);
			 Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		/**Navigate to testPlan Global Settings.**/
		Navigator.navigateTo("Verification Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Data Settings.***/
		for (WebElement Name : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("Data settings")) {
				Name.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**Click on Checkbox after text 'Analyze Sidebar Captions/Subtitles'.***/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Analyze Sidecar Captions/Subtitles");
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
			if(!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox  ONCE AGAIN  .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		/***Click on Text 'Analyze Sidecar Captions/Subtitles' such that pattern textbox appears**/
		for (WebElement Name : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (Name.getText().trim().contains("Analyze Sidecar Captions/Subtitles")) {
				Name.click();
				break;
			}
		}
		int pattern_present = 0;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj())) {
			if (null != elem.getAttribute("id")
					&& elem.getAttribute("id").contains("AnalyzeSubtitlesWithMedia_Pattern")) {
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().contains("input") && ele.getAttribute("name").contains("Pattern")) {
						pattern_present =1; 
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Pattern textbox is present . ", 1, "EQ", pattern_present, 1);
		/**Click on Save Button***/
		
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(elem.getText().trim().contains("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Save button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		/***Schedule a file***/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("TP_J_0152");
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0152 .", 1);
		/**Navigate to testPlan Global Settings.**/
		Navigator.navigateTo("Verification Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Data Settings.***/
		for (WebElement Name : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("Data settings")) {
				Name.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**Click on Checkbox after text 'Analyze Sidebar Captions/Subtitles' to disable.***/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Analyze Sidecar Captions/Subtitles");
		if(chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
			if(chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox  ONCE AGAIN  .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		/**Click on Save Button***/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().trim().contains("Save")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Save button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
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
