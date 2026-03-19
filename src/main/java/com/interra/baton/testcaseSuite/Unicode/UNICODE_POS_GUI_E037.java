package com.interra.baton.testcaseSuite.Unicode;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class UNICODE_POS_GUI_E037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user can set project folder as unicode folder for Local  checker.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_E037");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public UNICODE_POS_GUI_E037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		String LocalChecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", LocalChecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);
		
		/** Create new directory */	
		String  newDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			newDir = "d:\\뮻호뮻호";
		}
		else{
			newDir = "/Volumes/뮻호뮻호";
		}
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
//		/** Goto Checker Server */	 
		if(Checkers.accessCheckers().isCheckersServerExists(LocalChecker))
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Checker Server is already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);
//		// Add new Project
		Checkers.accessCheckers().projectFolderAction(LocalChecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(LocalChecker, newDir, "Set As Current", "Add");
		int flag = 0;
		int result = 0;
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement web = elementparser2.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", web)){
			if(flag == 1 && elem.getText().equals(newDir)){
				result = 1;
				break;
			}
			if(elem.getText().equals("Current Project Folder")){
				flag = 1;
			}
		}
		if(result == 1){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to unicode project folder.", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to unicode project folder.", 1, "EQ",0, 1);
		}
	
		
		/*		//Verification Manager Stop
				if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Verification Manager\"", "successfully"))
					objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",1,1);
				else {
					objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",0,1);
					return;
				}
				//Verification Manager Start
				Browser.getBrowserInstance().delay(60);
				if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Verification Manager\"", "successfully")){
					objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",1,1);
				}
				else {
					objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",0,1);
					return;
				}
		Browser.getBrowserInstance().delay(30);
		
		Home.accessHome().batonLogout(1);
		
		Browser.getBrowserInstance().delay(10);
		
		Home.accessHome().batonLogin("admin","admin",1);
		
		//go to project folder code
		Checkers.accessCheckers().gotoCheckerServerPage();
		Browser.getBrowserInstance().delay(3);
		//Click on Required Checker.
		int CheckerCol = 0;
		int exit = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			try{
				Table objTable = new Table(elem);
				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
				if(CheckerCol>0){
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						try{
							Table TableObj = new Table(elemObj);
							if(TableObj.getCellInstance(0, CheckerCol).getText().contains(LocalChecker)){
								WebUtility.accessWebUtility().clickElement(TableObj.getCellInstance(0, CheckerCol));
								exit = 1;
								break;
								}
						}catch(Exception e){}
						}
					if(exit == 1)
						break;
					}
				}catch(Exception e){  }
			}
		//Click on Project Folders
		int count,row,col,flag2;
		count=row=col=flag2=0;
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("table", wb);
		while (count < elemList.size()) {
			Table objTable = new Table(elemList.get(count));
			row = objTable.getRowCount();
			col = objTable.getColCountOfRow(row-1);
			for(int i =0 ; i<row; i++){
				for(int j =0; j<col; j++){
					if(objTable.getCellInstance(i, j).getText().trim().equals("Project Folders")){
						List<WebElement> list = new ArrayList<WebElement>();
						list = ElementParser.accessParser().getListOfElements("div",objTable.getCellInstance(i, j));
						for (WebElement e : list){
							TLM.accessTLM().addReport(" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "+ e.getAttribute("title").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							flag2 = 1;
							}
						}
					}
				}
			if(flag2 == 1)
				break;
			}
		//Click on Drop Down
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		
		/////
		
		int flag1 = 0;
		int result1 = 0;
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement web1 = elementparser1.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", web1)){
			System.out.println("the text at the   "+elem.getText());
			if(flag1 == 1 && elem.getText().equals(newDir)){
				result1 = 1;
				break;
			}
			if(elem.getText().equals("Current Project Folder")){
				flag1 = 1;
			}
		}
		
		
		if(result1 == 1){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder remains to default project folder even after starting and stopping the VM ", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder even after starting and stoppng the VM.", 1, "EQ",0, 1);
		}*/
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_E037.", 1);
		String  newDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			newDir = "d:\\뮻호뮻호";
		}
		else{
			newDir = "/Volumes/뮻호뮻호";
		}
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
		
		
	}

}



