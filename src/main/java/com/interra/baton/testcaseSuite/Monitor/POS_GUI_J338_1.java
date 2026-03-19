package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J338_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to save xml reports(FTP).");
		attributeMap.put("JIRA_ID", "BTN-25965");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J338");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J338_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J338.", 1);
		String firstFile = "10 minutes.mxf";
		String secondFile = "abc.mp3";
		String srcFilepath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation();
		String PopUpPath = SuiteUtility.accessSuiteUtility().getFTPLocation().replace("/BatonDump/", "");
		String firstFilePath = SuiteUtility.accessSuiteUtility().getFTPLocation() +"TestStreams"+"/"+"MXF"+"/"+ firstFile ;
		String secondFilePath = SuiteUtility.accessSuiteUtility().getFTPLocation() +"TestStreams"+"/"+"smallStream"+"/"+ secondFile ;
		
		//Select each file above and schedule the same.
		Folders.accessFolders().scheduleTask(firstFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		Folders.accessFolders().scheduleTask(secondFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(4);
		WebUtility.accessWebUtility().refreshBrowser();
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/**
		 * Select each File that we have scheduled
		 */
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on First File.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(firstFile)),1);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Second File.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(secondFile)),1);
		/**
		 * Click on Save Reports.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.isEnabled() && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Save Reports"))){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Save Reports.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		/**
		 * Select XML Format from dropdown.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("ddButtonXML") && elem.getText().equals("XML")){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on XML Dropdown Option.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Folder Location under FTP Content Location.
		 */
		//WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(webelementpop == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup not Found. Test execution stop.", 1, "EQ", 0, 1);
			return;
		} else {
			
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			List <WebElement> sasList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'sas')]//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(sasList.size() >= 1) {
				Iterator<WebElement> sasit = sasList.iterator();
				while(sasit.hasNext()) {
					WebElement SASele = sasit.next();
					if(SASele.isDisplayed() && null != SASele.getAttribute("class") && SASele.getAttribute("class").contains("dijitTreeExpandoOpened")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for sas Location ", 1, "EQ", WebUtility.accessWebUtility().clickElement(SASele), 1);
					}
					else {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already open ftp location ",1);
						
					}
				}
			}
			
			List <WebElement> ftpList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'ftp://btngui')]//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(ftpList.size() >= 1) {
				Iterator<WebElement> ftpit = ftpList.iterator();
				while(ftpit.hasNext()) {
					WebElement FTPele = ftpit.next();
					if(FTPele.isDisplayed() && null != FTPele.getAttribute("class") && FTPele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for FTP Location ", 1, "EQ", WebUtility.accessWebUtility().clickElement(FTPele), 1);
					}
					else {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already open ftp location ",1);
						
					}
				}
			}
			 Browser.getBrowserInstance().delay(5);
		
		List<WebElement> List = new ArrayList<WebElement>();
		List=ElementParser.accessParser().getListOfElements("span",webelementpop);
		int bit = 0 ;
		 for(WebElement elem:List){
			if(elem.getText().equals("BatonDump") && elem.isDisplayed()  && bit == 1){
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Baton Dump Location on Popup.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				Browser.getBrowserInstance().delay(5);
				break;
			} 
			if(elem.getText().equals(PopUpPath)){
				bit = 1;
			}
		}
		 /**
		  * Click on OK Button
		  */
		// SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		}
//		 for(WebElement elem:ElementParser.accessParser().getListOfElements("button",webelementpop)){
//			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("OkButton") && elem.getText().equals("OK")){
//				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on OK Button on Popup.", 1 ,"EQ", 
//						WebUtility.accessWebUtility().clickElement(elem),1);
//				break;
//			}
//		}
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		 /**
		  * Verify the Xml Files saved.
		  */
		 Browser.getBrowserInstance().delay(150);
		File desDir = new File(srcFilepath);
		File[] listdesFiles = desDir.listFiles();
		int flag =0;
		for (File xmlfile: listdesFiles) {
			String filename = xmlfile.getName();
			if((filename.endsWith(".xml")||filename.endsWith(".XML")) && (filename.contains("10 minutes") || filename.contains("abc"))) {
				flag ++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the xml files are present.", 1,
				"EQ",flag , 2);
		/**
		 * Delete the saved xml Files.
		 */
		for (File xmlfile: listdesFiles) {
			String filename = xmlfile.getName();
			if((filename.endsWith(".xml")||filename.endsWith(".XML")) && (filename.contains("10 minutes") || filename.contains("abc"))) {
				xmlfile.delete();
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J189 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(),1);
			}
	}
}