package com.interra.baton.testcaseSuite.SystemSettings;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH043 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify toaster message is displayed for UNC locationon saving baton system settings, if custom location provided does not have write permissions.");
		attributeMap.put("JIRA_ID", "BTN-33937");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH043");
		attributeMap.put("SVN_REVISION", "95058");
	}

	public POS_GUI_BH043(Browser browser) {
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
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH043 ..... ", 1);
		/** Now Registering a Shared Location */
		TreeMap<String, String > map = new TreeMap<String, String>();
		String FilePath = this.getSharedLocationPath();
		map.put("Location *", FilePath);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		Browser.getBrowserInstance().delay(5);
		
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		/** Navigate to textbox for 'Delete retained files older than' **/
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Enable Retain downloaded content policy");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().setCheckBoxUsingJavaScript(elem, exc, 1);
		
		/** Navigate to textbox to click such that popup appears. **/
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
//			if (null != ele.getAttribute("class")
//					&& ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")
//					&& ele.getText().contains("Click to select location")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",
//						1);
//				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
//					if (el.isDisplayed() && el.getTagName().equals("input")
//							&& el.getAttribute("class").contains("dijitReset dijitInputInner")) {
//						TLM.accessTLM().addReport(
//								"[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",
//								WebUtility.accessWebUtility().clickElement(el), 1);
//						Browser.getBrowserInstance().delay(4);
//						break outer;
//					}
//				}
//			}
//		}
		WebElement localdownload = CommonUtility.getElement("LOCAL_DOWNLOAD_INPUT");
		WebUtility.accessWebUtility().clickElement(localdownload);
		Browser.getBrowserInstance().delay(2);
		List<WebElement> elelist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='"+FilePath+"']"));
		for(WebElement ele : elelist) {
			if(ele.isDisplayed()) {
				ele.click();
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Select");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Read/Write permission not available at the custom location "+FilePath);
		String msgDeleteALLTemplate = null;
	    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[Test Case : POS_GUI_BH043 ] Correct Toater message is being appeared ", 1, "EQ", flag ,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH043", 1);
		String FilePath = this.getSharedLocationPath();
		String [] contentLoc = {FilePath};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
	}

	/*** Return Shared Content Location path ***/
	public String getSharedLocationPath() {
		String path = "Null";
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator+"batonDump"+File.separator+"Verification Settings";
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
			String filePath = FilePath;
			BufferedReader br;
			try {
				br = new BufferedReader(new FileReader(filePath + "/Shared_Loc_Without_Write_Permission_BH43.txt"));
				path = br.readLine();
				br.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			return path;
		} else {
			return "/Volumes/BatonGuiAutomation_SHARED";
		}
	}
}