package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class POS_GUI_I351 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that shortcuts can be scheduled manually if shortcut and original file are both placed at different UNC locations");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I351");
		attributeMap.put("SVN_REVISION", "95072");
	}
	public POS_GUI_I351(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws IOException
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws IOException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I351", 1);
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "LocalLocation");
		map.put("Location *", "D:");
		if (ContentLoc.accessContentLoc().isContentLocationExists("D:", 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		/***Delete the shared location**/
		String[] contentLocArr = {SuiteUtility.accessSuiteUtility().getSharedLocationPath()};
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"+ File.separator + "ShortCutsFile" + File.separator + "ABC - Shortcut.lnk";
//		String Res = "No files could be scheduled for verification. Target Content Location for shortcut "+Path+" could not be found.";
//		String S1 = Res.toLowerCase();
		String S1 = "No files could be scheduled for verification.";
		this.scheduleTask(Path,"AllFormatTestPlan", "Normal");
		String string_to_be_verified = SuiteUtility.accessSuiteUtility().getToasterMessage();
		int result1 = 0;
		String S2 = string_to_be_verified;
		if(S1.contains(S2))  
			result1 = 1;
		TLM.accessTLM().addReport("Original file is being scheduled", 1, "EQ", result1, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_I351", 1);
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		String[] contentLocArr = {"D:"+ File.separator+" on " + hostname};
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *",SharedPath);
		map.put("Login","media");
	    map.put("Password","CMmzG^t6HUhw");
		RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", map, null);
		
		
		
		
	}

	public void scheduleTask(String Path,String TestPlan,String Priority){

		TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : This API schedule File/Folder for verification.", 1);
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(Path);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : Working for Scheduling  for Verification.", 1);
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = null;
		WebElement wb = null;
		try {
			elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
			wb = elementparser.getElementObj();
			//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
		}catch(Exception error) {}
		//Clicking on the Verification button
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
		{
			return;
		}
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickonRadioButtonTestPlan(webelementpop, TestPlan);
		//Setting Priority
		//		this.setPriority(webelementpop, Priority);
		if (Priority.equals("null")){
			this.objBrowser.objTLM.addReport("ALB [Folders::SetPriority] : There is no priority to be set.", 1);
		} else {
			/******** Select Priority. *********/
			for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webelementpop)) {
				try{
					if(elem.getText().contains(Priority)){
						this.objBrowser.objTLM.addReport(" [ API | scheduleTask ] : "+ Priority +" is selected as priority.",
								1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					}
				} catch(Exception e){	}
			}
		}
		Browser.getBrowserInstance().setAPIStepMark(51);
		Folders.accessFolders().clickverifybutton(webelementpop);
	}
}
