package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0754 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_A_754 : Verify that user can download JSON reprots of all the selected tasks from button 'Save Reports' on Tasks page.>" +
									"<VR_A_755 : Verify that user can download JSON reprots of all the selected tasks from button 'Save Reports' on Tasks Search page.>");
		attributeMap.put("JIRA_ID", "BTN-32834");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_754, VR_A_755");
		attributeMap.put("SVN_REVISION","95539");	
	}
	public VR_A_0754 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0754", 1);
		/**Remove the content location "D:" if already present.**/
		String hostname = null;
		try {
			hostname = InetAddress.getLocalHost().getHostName();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Error in finding hostname. ", 1);
		}
		String contentLoc = "D:";
		String[] contentLocArr = { contentLoc };
		try {
			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : D: Location has not been registered initially. ",
					1);
		}
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *", "D:");
		/** Register a local location */
		ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
		Browser.getBrowserInstance().delay(5);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String dlocation = "D:" + File.separator + "VR_A_0754_reports";
		File directory = new File(dlocation);
		if (!directory.exists()) {
			System.out.println("Folder didnt exist but has been created.");
			directory.mkdir();
		} else
			System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator + "10 minutes.mxf";
		String Path2 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator + "2232.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		verifyFileParams.clear();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path2);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(4);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		selectJsonReportOption();
		selectLocationonPopup();
		/**Check for the downloaded report in TP_Exports Folder in Downloads.**/
		Browser.getBrowserInstance().delay(10);
		String downloadname = null;
		File dir = new File(dlocation);
		int flag = 0;
		for (File f : dir.listFiles()) {
			downloadname = f.getName();
			TLM.accessTLM().addReport("Name of file obtained is : " + downloadname.toString(), 1);
			if (downloadname != null && downloadname.contains("10 minutes_") && downloadname.contains("json")) {
				flag++;
			}
			if (downloadname != null && downloadname.contains("2232_") && downloadname.contains("json")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can download JSON reprots of all the selected tasks from button 'Save Reports' on Tasks page. ",1, "EQ", flag, 2);
		/** Delete the file created above in TP_Exports. **/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		/** Navigate to TASK Search **/
		Navigator.navigateTo("Search");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/** Click on Search Button. **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("searchbutton") && elem.getText().trim().contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		selectJsonReportOption();
		selectLocationonPopup();
		/**Check for the downloaded report in TP_Exports Folder in Downloads.**/
		Browser.getBrowserInstance().delay(10);
		downloadname = null;
		dir = new File(dlocation);
		flag=0;
		for (File f : dir.listFiles()) {
			downloadname = f.getName();
			TLM.accessTLM().addReport("Name of file obtained is : " + downloadname.toString(), 1);
			if (downloadname != null && downloadname.contains("10 minutes_") && downloadname.contains("json")) {
				flag++;
			}
			if (downloadname != null && downloadname.contains("2232_") && downloadname.contains("json")) {
				flag++;
			}
		}
		System.out.println(flag);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can download JSON reprots of all the selected tasks from button 'Save Reports' on Tasks Search page. ",1, "EQ", flag, 2);
		/** Delete the file created above in TP_Exports. **/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0754.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Remove the content location "D:" if already present.**/
		String hostname = null;
		try {
			hostname = InetAddress.getLocalHost().getHostName();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Error in finding hostname. ", 1);
		}
		String contentLoc = "D:";
		String[] contentLocArr = { contentLoc };
		try {
			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : D: Location has not been registered initially. ",
					1);
		}
		String dlocation = "D:" + File.separator + "VR_A_0754_reports";
		File directory = new File(dlocation);
		if (directory.exists()) {
			TLM.accessTLM().addReport("Folder is being deleted.", 1);
			directory.delete();
		} else
			System.out.println("Folder already deleted.");
	}
	
	public void selectJsonReportOption() {
		/** Select All the scheduled files **/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("#");
		if (chkbox != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Checkbox . ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(3);
			if (!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Checkbox ONCE AGAIN. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(3);
			}
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox element not found.", 1);
		}
		/*** Click on Save Reports option to download Json Report **/
		for (WebElement elm : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elm.getAttribute("data-dojo-attach-point")
					&& elm.getAttribute("data-dojo-attach-point").contains("saveReportsText")
					&& elm.getText().trim().contains("Save Reports")) {
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : Clicking on Save Reports button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("ddButtonJSON") && elem.getText().equals("JSON")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on JSON option . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
	}
	
	public void selectLocationonPopup() {
		/** Select the location on popup. **/	
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup not Found. Test execution stop.", 1, "EQ", 0, 1);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1, 1);
			Browser.getBrowserInstance().delay(3);
			List<WebElement> ele = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'D:')]//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			for(WebElement ele1:ele ) {
			if (ele1 != null && ele1.isDisplayed() && ele1.getAttribute("class").contains("dijitTreeExpandoClosed")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for Local Location D: ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele1), 1);
			}
			}
			Browser.getBrowserInstance().delay(3);
			/**Click on Local Folder (VR_A_754)created above label to select that location.*/
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if (elem.getText().equals("VR_A_0754_reports")) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on VR_A_0754_reports Folder.", 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					if (!elem.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on VR_A_0754_reports Folder once again.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					}
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			/**Click on OK Button.**/
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("button", popup)) {
				if (null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("OkButton")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ",
							WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					break;
				}
			}
		}
		/**Click on OK on Popup.**/
		Browser.getBrowserInstance().delay(2);
		WebElement popup1 = null;
		try {
			for (WebElement el : CommonUtility.getListOfElements("BATON_POPUP")) {
				if (el.isDisplayed()) {
					popup1 = el;
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (popup1 == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Request Confirmation Popup not Found.", 1);
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Text on Popup cannot be verified as code is not able to catch the popup sometimes .",
					1);
		} else {
			if (popup.getText().contains("Request has been submitted successfully, Reports are being copied to")&& popup.getText().contains("D:")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text on Popup is verified .", 1, "EQ", 1, 1);
			}
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
				System.out.println(popup1.getText());
				if (null != elem.getAttribute("type") && elem.getAttribute("type").equals("button")
						&& elem.getAttribute("value").equals("OK")) {
					TLM.accessTLM().addReport(
							"[REPORT | executeTestcase] : Clicked on OK button on Confirmation Popup.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
		}
	}
}