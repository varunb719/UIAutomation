package com.interra.baton.testcaseSuite.Profiler;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W295 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can profile IMF supplemental packages.");
		attributeMap.put("JIRA_ID", "BTN-36167");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W295");
		attributeMap.put("SVN_REVISION","95678");
	}

	public POS_GUI_W295 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W295", 1);
		/***   Clean Project Directory.  ***/ 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		/***   To delete the ignored files.  ***/
		ArrayList<String> list=new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/*** Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/*** Schedule file for Profiling. ***/
//		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
//		Path = Path+File.separator+"Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"20th Century Fox LA"+File.separator+"BTN-30865"+
//				File.separator+"Recursive_Scan"+File.separator+"IMF_VF_Demo_Generic"+File.separator+"IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV"+
//				File.separator+"PKL_850b4237-dea5-428c-819a-1409ee98bf82.xml";
		String Path = SuiteUtility.accessSuiteUtility().get88Location() + "/JiraStreamArchive/BTN/Upto_2018/20th Century Fox LA/BTN-30865/Recursive_Scan/IMF_VF_Demo_Generic/IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV"+
         "/PKL_850b4237-dea5-428c-819a-1409ee98bf82.xml";
		this.AddAsset(Path,new String []{"ALL"});
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Profile");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Open Verification Report**/
		Navigator.navigateTo("Profiles");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV");
		Browser.getBrowserInstance().delay(5);

//		String Sata = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
		String Result = SuiteUtility.accessSuiteUtility().get88Location() +"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1,"+SuiteUtility.accessSuiteUtility().get88Location()+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV";
		/** Get file name and call.*/
		HashMap<String,String> data = new  HashMap<String,String>();
		String path = "";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("in-process")){
					System.out.println("in-process folder");
				}else{
					path = oldDir + "\\" + name;
					data = Checkers.accessCheckers().getCheckercfgDetail(path);
					System.out.println(data);
				}
			}
		}
		String s = data.get("auxfilepath");
		System.out.println(s);
		TLM.accessTLM().addReport(" REPORT | TestCases ] : auxfilepath reported correctly",1, "EQ", data.get("auxfilepath").contains(Result.replace(" ", ""))  ?1:0, 1);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		/***  Click on Video on side container  ***/
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:bdd94c2b-3e9b-4017-bc28-933cb3fc1685")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:bdd94c2b-3e9b-4017-bc28-933cb3fc1685 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:8a4dc79e-3e93-4fe9-bdde-0e68f3a63485")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:8a4dc79e-3e93-4fe9-bdde-0e68f3a63485 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:249d19c7-ee13-4ba0-af1b-a57951ae7ba9")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:249d19c7-ee13-4ba0-af1b-a57951ae7ba9 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
		}
		TLM.accessTLM().addReport("[Testcase | POS_GUI_W295] : hierarchy is getting created properly after profiling given IMF stream", 1, "EQ", flag, 3);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W295.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}

	public void AddAsset(String folderPath,String []fileName) {
		TLM.accessTLM().addReport("ALB [Folders::profileTask] : This API schedule File/Folder for profile.......", 1);
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
		/** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			System.out.println(web.getAttribute("class"));
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(folderPath);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		if(fileName[0].equalsIgnoreCase("ALL")){
			this.objBrowser.objTLM.addReport("ALB [Folders::profileTask] : Working for Scheduling of Folder for profiling.", 1);
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
			WebElement wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");  
			this.clickingAddAssetTab(); 
			SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV");
			SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1");
			return;
		}
		else{
			this.objBrowser.objTLM.addReport("ALB [Folders::profileTask] : Working for Scheduling of File for profiling.", 1);
			for(String name:fileName){			
				Folders.accessFolders().tableParsing(name);
			}
			this.clickingAddAssetTab(); 
			return;
		}
	}
	public void clickingAddAssetTab(){
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("FOLDER_BOTTOM_BUTTON"); // FOLDER_BOTTOM_BUTTON
		WebElement	wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "arrowBtnDom");
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDER_BOTTOM_BUTTON");
		wb = elementparser.getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("ALL", wb)){
			System.out.println(e.getText().trim());
			if(e.getText().trim().equals("Add Asset") && (e.getTagName().equals("ul")||e.getTagName().equals("a"))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on "+ e.getText() 
				+ " button for Profiling Files",1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				return;
			}
		}
	}
}