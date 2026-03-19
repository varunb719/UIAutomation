package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH019 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","POS_GUI_BH19 : Check dowload repository path for a file, the BVR should contain the path" +
									"POS_GUI_BH22 : Check if custom location is Local. Credentials should not be there in BVR");
		attributeMap.put("JIRA_ID", "BTN-32927");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH19"+","+"POS_GUI_BH22");
		attributeMap.put("SVN_REVISION", "95054");
	}

	public POS_GUI_BH019(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH019", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
		File LocalDir = new File("D:" + File.separator + "Test_BH019");
		try {
			if (!LocalDir.exists()) {
				LocalDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Unicode Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Unicode already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Unicode not created.", 1);
		}
		/**Delete content**/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder("D:" + File.separator + "Test_BH019");
		String hostname = null;
		try{
			hostname = InetAddress.getLocalHost().getHostName();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Error in finding hostname. ", 1);
		}
		String contentLoc = "D:"+File.separator+" on "+hostname;
 		String[] contentLocArr = {contentLoc };
 		try {
 			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
 		} catch (Exception e) {
 			TLM.accessTLM().addReport("[REPORT | executeTestcase] : D: Location has not been registered initially. ", 1);
 		}
 		/***Again register the Location**/
 		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *", "D:\\");
		map.put("Name *", "Local D Location");
		ContentLoc.accessContentLoc().registerContentLoaction("san", map, 1);
// 		ContentLoc.accessContentLoc().registerlocalContentLoactionAPI();
		Browser.getBrowserInstance().delay(3);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Click on Edit Button **/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/** Navigate to section 'Local Downloads on Checker' **/
		WebElement retainElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Retain downloaded files");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", retainElem);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file found. ", 1);
		if (!retainElem.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file is enabled. ", 1,
					"EQ", WebUtility.accessWebUtility().clickElement(retainElem), 1);
			Browser.getBrowserInstance().delay(3);
		}
		/** Navigate to textbox to click such that popup appears. **/
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if (null != ele.getAttribute("class")
					&& ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",
						1);
				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
					if (el.isDisplayed() && el.getTagName().equals("input")
							&& el.getAttribute("class").contains("dijitReset dijitInputInner")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(el), 1);
						Browser.getBrowserInstance().delay(4);
						break outer;
					}
				}
			}
		}
		/*** Validate that the popup appears. **/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup doesnot appear to select the  location. ", 1,
					"EQ", 1, 0);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			List <WebElement> eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='"+contentLoc+"']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(eleList.size() >= 1) {
				Iterator<WebElement> it = eleList.iterator();
				while(it.hasNext()) {
					WebElement ele = it.next();
					if(ele.isDisplayed() && null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for BatonDump ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
					}
				}
			}
			Browser.getBrowserInstance().delay(3);
			/**Click on play_1 label to select that location.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(elem.getText().equals("Test_BH019")) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Unicode Folder.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					if(!elem.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Unicode Folder again. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					}
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			/**Click on OK Button.**/
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").contains("Select")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					break;
				}
			}
		}
		/** Click on Save Button **/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		/**Now Schedule a file from FTP Location**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation() 
				+ "TestStreams/GXFStreams/Profile.gxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(15);
		String taskID = SmartFolder.accessSmartFolder().checkForFilesOnTaskPage();
		String reportBVR = null;
		try {
			reportBVR = SmartFolder.accessSmartFolder().getBVRReport(taskID);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Error while fetching BVR Report. ", 1);
		}
 		int flag =0;
		if (reportBVR.contains("D:") && reportBVR.contains("Test_BH019")) {
			flag =1;
		}
		/*** Validate the Locations appeared on the popup. **/
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Download path is present in BVR Report. ",1, "EQ", flag, 1);
		/**Validate the values of username and password***/
		int username = 0;
		int password =0;
		if (reportBVR.contains("login=\"btngui\"")) {
			username =1;
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Username 'btngui' is displayed. ", 1);
		}
		if (!reportBVR.contains("password=\"btngui\"")) {
			password =1;
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Password is encoded. ", 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Credentials are not present as password is encoded. ",1, "EQ", (username==1 && password==1)?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH019", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
		File desDir = new File("D:" + File.separator + "Test_BH019");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder("D:" + File.separator + "Test_BH019");
		if(desDir.exists()){
			desDir.delete();
		}
		String hostname = null;
		try{
			hostname = InetAddress.getLocalHost().getHostName();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Error in finding hostname. ", 1);
		}
		String contentLoc = "D:"+File.separator+" on "+hostname;
 		String[] contentLocArr = {contentLoc };
 		try {
 			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
 		} catch (Exception e) {
 			TLM.accessTLM().addReport("[REPORT | executeTestcase] : D: Location has not been registered initially. ", 1);
 		}
	}
}