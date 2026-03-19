package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I362 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Test case Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","verify that checker.cfg has path of json file in auxfile path");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I362,POS_GUI_I366");
		attributeMap.put("SVN_REVISION", "95678");
	}

	public POS_GUI_I362(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Test case *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I362", 1);
		/*** Clean Project Directory. ***/
		String oldDir = "C:" + File.separator + "Baton"  + File.separator+ "projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		String Sata = SuiteUtility.accessSuiteUtility().get88Location();
		String file = Sata+File.separator+"JiraStreamArchive"+File.separator+"BTN"+File.separator+"2018"+File.separator+"20th Century Fox LA"+File.separator+"BTN-31634"+File.separator+"Json_Sample"+File.separator+"Baton_JSON_Example.mp4";
		String asset = Sata+File.separator+"JiraStreamArchive"+File.separator+"BTN"+File.separator+"2018"+File.separator+"20th Century Fox LA"+File.separator+"BTN-31634"+File.separator+"Json_Sample"+File.separator+"Baton_JSON_Example.json";
		// Result = \\192.168.4.66\sata\Baton\Baton Customer\JIRA\20th Century Fox LA\BTN-31634\Json_Sample\Baton_JSON_Example.json
		String Result = Sata+File.separator+"JiraStreamArchive"+File.separator+"BTN"+File.separator+"2018"+File.separator+"20th Century Fox LA"+File.separator+"BTN-31634"+File.separator+"Json_Sample"+File.separator+"Baton_JSON_Example.json";
		ArrayList<String> assetList = new ArrayList<>();
		assetList.add(asset);
		/*** POS_GUI_I366  Adding Asset list using absolute ***/
		this.verifyFileAddingAbsoluteAsset(file, assetList, "MP4 Test Plan","Verify");
		Browser.getBrowserInstance().delay(30);
		/** Wait for task finished. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(30);
		HashMap<String, String> data = new HashMap<String, String>();
		String Path = "";
		File file1 = new File(oldDir);
		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				if (name.contains("in-process")) {
					System.out.println("in-process folder");
				} else {
					Path = oldDir + File.separator + name;
					data = Checkers.accessCheckers().getCheckercfgDetail(Path);
					System.out.println(Path);
				}
			}
		}
		TLM.accessTLM().addReport("auxfilepath : "+ data.get("auxfilepath"), 1);
		TLM.accessTLM().addReport(" REPORT | TestCases ] : auxfilepath reported correctly", 1, "EQ",data.get("auxfilepath").contains(Result.replace(" ", "")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I362.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
	
	public void verifyFileAddingAbsoluteAsset(String fileTobeVerified, ArrayList<String> assetList, String TestPlan,String Action) {
		/*** POS_GUI_I366  Adding Asset list using absolute ***/
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Folders.accessFolders().searchFilePathUsingBreadCrumb(fileTobeVerified);
		WebElement dropdown = FolderOR.getElement("ARROW_ICON");
		TLM.accessTLM().addReport("Clicking on Arrow Button ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(dropdown), 1);
		String Xpath = null;
		Browser.getBrowserInstance().delay(2);
		WebElement ele = FolderOR.getElement("ADD_ASSET");
		TLM.accessTLM().addReport("Clicking on AddAsset Button", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(ele), 1);
		Browser.getBrowserInstance().delay(5);
		for (int i = 0; i < assetList.size(); i++) {
			Xpath = "//input[@type='text' and @placeholder='Enter absolute path to select in hierarchy']";
			ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			ele.click();
			ele.sendKeys(assetList.get(i));
			ele.sendKeys(Keys.ENTER);
		}
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Baton_JSON_Example.json");
		WebUtility.accessWebUtility().selectFormButton(null, "Baton_JSON_Example.json");
		if (Action.contains("Profile")) {
			TLM.accessTLM().addReport("Clicking on Profile button ", 1);
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Profile");
			return;
		} else if (Action.contains("Verify")) {
			TLM.accessTLM().addReport("Clicking on Verify button ", 1);
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Verify");
			ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(TestPlan);
			TLM.accessTLM().addReport("Selecting Test Plan ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele),
					1);
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Verify");
		}
	}
}
