package com.interra.baton.testcaseSuite.GOTO_FOLDER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AF026 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can explore a unicode folder in shared content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AF026");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_AF026 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AF026",	1);
		
		Folders.accessFolders().gotoFoldersPage();
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
			
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM
						.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
//				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"UniCodeStreams"+File.separator+"ÚªÝªÔªãª«§-D.ts.mxf");
//				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"UniCodeStreams"+File.separator+"ڪݪԪ㪫�-D.ts.mxf");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		
		WebElement wb = elementparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");

		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		
		wb = elementparser.getElementObj();
		
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		Folders.accessFolders().clickonRadioButtonTestPlan(webelementpop, "Video Test Plan");

		Folders.accessFolders().clickverifybutton(webelementpop);
		Browser.getBrowserInstance().delay(5);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		WebUtility.accessWebUtility().refreshBrowser();
		
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("field-FileName")) {
				if(elem.getText().contains("ÚªÝªÔªãª«§-D.ts.mxf")){
//				if(elem.getText().contains("ڪݪԪ㪫�-D.ts.mxf")){
					flag = 1;
				}
			}
		}
	
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_AF026 ] : Baton successfully explored the path from local location and unicode file got scheduled successfully ...",1,"EQ", flag , 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AF026", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}