package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH059 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check for package bitrate files- IMF,nested HLS");
		attributeMap.put("JIRA_ID", "BTN-34963");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH059");
		attributeMap.put("SVN_REVISION", "95815");
	}

	public POS_GUI_BH059(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH059", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
		/** Navigate to Baton System Settings under Setup **/
		File LocalDir = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Error");
		try {
			if (!LocalDir.exists()) {
				LocalDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  New Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder not created.", 1);
		}
		/**Delete content**/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Error");
		/** Navigate to Baton System Settings under Setup **/
		File LocalDir1 = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Success");
		try {
			if (!LocalDir1.exists()) {
				LocalDir1.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  New Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder not created.", 1);
		}
		/**Delete content**/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Success");
		/**Import a test plan**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().importTestplan("DisableAllLogandCheck_Testplan.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}
		try {
			Testplan.accessTestplan().importTestplan("POS_GUI_BH059.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}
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
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Retain downloaded files");
		if(chkbox != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 0);
		}
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", chkbox);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file found. ", 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file is Clicked. ", 1,"EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file is Clicked ONCE AGAIN. ", 1,"EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(3);
		}
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Retain downloaded files");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Files with error(s) or warning(s)");
		Browser.getBrowserInstance().delay(3);
		/** Navigate to textbox to click such that popup appears. **/
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if (null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",1);
				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
					if (el.isDisplayed() && el.getTagName().equals("input") && el.getAttribute("class").contains("dijitReset dijitInputInner")) {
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
			List <WebElement> eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='"+SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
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
			/**Click on above create folder label to select that location.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(elem.getText().equals("POS_GUI_BH059_Error")) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Folder created above.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					if(!elem.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on created Folder again. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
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
		/**Click on + icon**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("wbPlusIcon") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[Report | executeTestcase] : Plus icon found on page.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on another textbox such that the popup appears**/
		int i=0;
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if (null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitPlaceHolder dijitInputField")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ",1);
				for (WebElement el : ElementParser.accessParser().getListOfPrecedingSiblingElements(ele)) {
					if (i==1 && el.isDisplayed() && el.getTagName().equals("input") && el.getAttribute("class").contains("dijitReset dijitInputInner")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box to select the location. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(el), 1);
						Browser.getBrowserInstance().delay(4);
						break outer;
					}
				}
				i++;
			}
		}
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (popup == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup doesnot appear to select the  location. ", 1,"EQ", 1, 0);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			List <WebElement> eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='"+SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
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
			/**Click on above create folder label to select that location.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(elem.getText().equals("POS_GUI_BH059_Success")) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on POS_GUI_BH059_Success folder.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					if(!elem.isSelected()) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on POS_GUI_BH059_Success folder again. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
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
		/***Click on Save Button**/
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (ele.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(ele), 1);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(1);
		/**Now Schedule a file from FTP Location**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("POS_GUI_BH059");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation() 
				+ "TestStreams/CPLFiles/Apple-HLS/ASOE1008311200052022_Layer1_vod.m3u8");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/***Schedule another Package File***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams.clear();
		verifyFileParams.addElement("DisableAllLogandCheck_Testplan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation() 
				+ "TestStreams/CPLFiles/Apple-HLS/ASOE1008311200052022_Layer1_vod.m3u8");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(15);
		/**Now validate the directory.**/
		File desDir = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Error");
		File[] listdesFiles = desDir.listFiles();
		int flag =0;
		int count =0;
		for (File file: listdesFiles) {
			if(file.isDirectory()) {
				count ++;
			}
			if(file.isDirectory() && file.getName().contains("ASOE1008311200052022_Layer1_vod_m3u8")) {
				flag ++;
				for(File downloadFile : file.listFiles()) {
					for(File playFile : downloadFile.listFiles()) {
						if(playFile.getName().contains("ASOE1008311200052022_Layer1_vod.m3u8")) {
							flag ++;
						}
					}
				}
			}
		}
		/*** Validate the Locations appeared on the popup. **/
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : File containing errors is only moved and successful files are not moved. ",1, "EQ", (flag==2 && count==1)?1:0, 1);
		desDir = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Success");
		listdesFiles = desDir.listFiles();
		flag =0;
		count =0;
		for (File file: listdesFiles) {
			if(file.isDirectory()) {
				count ++;
			}
			if(file.isDirectory() && file.getName().contains("ASOE1008311200052022_Layer1_vod_m3u8")) {
				flag ++;
				for(File downloadFile : file.listFiles()) {
					for(File playFile : downloadFile.listFiles()) {
						if(playFile.getName().contains("ASOE1008311200052022_Layer1_vod.m3u8")) {
							flag ++;
						}
					}
				}
			}
		}
		/*** Validate the Locations appeared on the popup. **/
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : File containing success are moved successful location, not the error ones. ",1, "EQ", (flag==2 && count==1)?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH059", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(), 1);
		}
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
		/**Click on - icon**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("wbMinusIcon") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[Report | executeTestcase] : Minus icon found on page.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		/**Click on Save Button**/
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (ele.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(ele), 1);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(1);
		/**Remove the imported test plan**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("DisableAllLogandCheck_Testplan", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_BH059", null);
		File desDir = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Error");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Error");
		if(desDir.exists()){
			desDir.delete();
		}
		desDir = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Success");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "POS_GUI_BH059_Success");
		if(desDir.exists()){
			desDir.delete();
		}
	}
}