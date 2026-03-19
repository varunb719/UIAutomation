package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0022 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the values shown in drop down menu Define new logical program with  for Audio Program Configuration  present in Global Settings..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0022");
		attributeMap.put("SVN_REVISION","67650");	
	}
	public TP_J_0022(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0022 ..... ",1); 
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb= elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for(WebElement Name :SettingName){
			if(Name.getText().equals("Common settings")){
				Name.click();
			}
			if(Name.getText().equals("Audio settings")){
				Name.click();
				break;
			}}		
		elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb= elementparser1.getElementObj();
		WebElement Tableregion = null;
		Table objTable  =null;
		List<WebElement> Divlist= ElementParser.accessParser().getListOfElements("div",wb);
		for(WebElement div : Divlist){
			if(div.getAttribute("class")!=null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")){
				if(div.isDisplayed()){
					Tableregion =div;
					break;
				}}
		}		
		int flag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("table",Tableregion)){
			try{			
				objTable = new Table(elem);
				break;
			}
			catch(Exception e){
				e.printStackTrace();
			}
		}			
		int Row =objTable.getRowCount();
		int Col =objTable.getColCountOfRow(Row-1);
		for(int row=0;row<Row;row++){					
			if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().equals("Audio Program Configuration")){
				List<WebElement> list = new ArrayList<WebElement>();				
				list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));					
				for (WebElement e : list) {																
					if(e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Clicking on dropdown button  for Define track layout for",
								1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
						break;
					}}
				// step 2 :Click on drop down menu for �Define track layout :� for Audio Program Configuration
				ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				List<WebElement> list1 = new ArrayList<WebElement>();						
				list1=ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());	
				for(WebElement  elem1 : list1){
					// step 3 :Select "8" from drop down menu and click on �+� button.
					if(elem1.getText().trim().equals("4")){								
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Clicking on Define track layout for  "+elem1.getText(),
								1, "EQ",WebUtility.accessWebUtility().clickElement(elem1)==1?1:0, 1);									                       	                        	
					}
				}			
				for (WebElement e : list) {
					// Click on + button
					try{
						if(e.getAttribute("role")!=null){								
						}
						if(e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation")){
							TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Clicking on + icon for  Define track layout for",
									1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);		
							break;
						}}
					catch(Exception e2) {}
				}					
				elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				wb= elementparser1.getElementObj();
				List<WebElement> list3 = new ArrayList<WebElement>();				
				list3 = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));					
				for (WebElement e : list3) {							
					if(e.getAttribute("role")!=null){
						e.getAttribute("role");
					}
					if(e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Clicking on drop down icon for  Define new logical track",
								1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
						break;
					}
				}
				ElementParser DropDown1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				List<WebElement> list4 = new ArrayList<WebElement>();	
				list4=ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
				for(WebElement  elem1 : list4){		
					//Step 4 : Select "4" in "Define new logical track with: ".
					if(elem1.getText().trim().equals("4")){
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Clicking on Define new logical track"+elem1.getText(),
								1, "EQ",WebUtility.accessWebUtility().clickElement(elem1)==1?1:0, 1);		
						break;                      	
					}
				}
				for(WebElement e :list3){
					// Click on + button
					try{
						if(e.getAttribute("role")!=null){									
						}
						if(e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation") && !e.getText().equals("Remove configuration")){
							TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Clicking on + icon for  Define new logical track",
									1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);		
							break;
						}}
					catch(Exception e2) {}}
				elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				wb= elementparser1.getElementObj();
				List<WebElement> list5 = new ArrayList<WebElement>();
				list5 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row,1));	
				for(WebElement e:list5){	
					System.out.println(e.getText());
					if(e.getText().equals("L,R,C,S")){
						TLM.accessTLM().addReport(" [ REPORT | MESS ] : Clicking on "+e.getText()+" appear for Audio Program Configuration present in Global Settings.",1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
						break;
					}
				}
				Browser.getBrowserInstance().delay(2);
				WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
				List<WebElement> List=ElementParser.accessParser().getListOfElements("input",webelementpop);
				for(WebElement elm : List){
					if(elm.getAttribute("value")!=null && elm.getAttribute("value").equals("L,R,SL,SR")){
						TLM.accessTLM().addReport(" [ REPORT | MESS ] : Clicking on "+elm.getAttribute("value")+" from Edit channel map .",1, "EQ",WebUtility.accessWebUtility().clickElement(elm)==1?1:0, 1);
						break;
					}
				}
				List<WebElement> ChangeList=ElementParser.accessParser().getListOfElements("span",webelementpop);
				for(WebElement elm : ChangeList){
					if(elm.getText()!=null && elm.getText().equals("Change")){
						TLM.accessTLM().addReport(" [ REPORT | MESS ] : Clicking on Change button.",1, "EQ",WebUtility.accessWebUtility().clickElement(elm)==1?1:0, 1);
						break;
					}
				}
			}
		}
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb)){							 
			if(Elem.getText().equals("Save")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Click on save button ",
						1, "EQ",WebUtility.accessWebUtility().clickElement(Elem)==1?1:0, 1);											 
				break;
			}
		}
		/***  Import testplan ***/
		this.Importingtestplan();  		
		/** 2.Schedule any video stream containing some errors */	
		/** New Steps **/
		/*** To schedule a single stream.  ***/
		Object TaskReport = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Copied TestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams
		.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+File.separator+"MXFStreams"+File.separator+"LOC"+File.separator+"1189265-1-1.mxf");
		/*******************************************************************/
		try {
			TaskReport = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**3.After stream is scheduled successfully,open its Verification Report.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("1189265-1-1.mxf");
		HashMap<String,HashMap<String,HashMap<String,String>>> data1 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("BWF Audio (ID=768,Parent=1)");
		System.out.println(data1);
		for(String key : data1.keySet()){
			for(String Error : data1.get(key).keySet()){
				if(!(data1.get(key).get(Error).get("errorType").equals("Audio Description") || data1.get(key).get(Error).get("errorType").equals("Audio Quality"))){
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Errors related only to Audio description & Audio Quality  are not  being displayed in audio node",1, "EQ",0, 1);	
					return;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0022] :Errors related only to audio description are being displayed in audio node",1, "EQ",1, 1);		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	public void Importingtestplan() throws XmlRpcException{
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "Copied TestPlan");
		ArrayList<String> array = new ArrayList<String>();
		array.add("Enable log for all Auto QC features");
		array.add("Enable check for all Auto QC features");	
		Testplan.accessTestplan().selectTestplanAction("Copied TestPlan",array,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0022 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied TestPlan");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("Audio settings")) {
				Name.click();
				break;
			}
		}
		int flag = 0;
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		wb = elementparser1.getElementObj();
		for(WebElement e :  ElementParser.accessParser().getListOfElements("span", wb)){
			try {
				if (e.getAttribute("class") != null && e.getAttribute("class").equals("dijitReset dijitInline dijitButtonText")
						&& e.getText() !=null &&  e.getText().equals("Remove configuration")) {
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0510] :Clicking on Remove configuration ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
					flag ++;
				}
				if(flag==2){
					break;
				}
			} catch (Exception e2) {
			}
		}
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		WebElement wb1 = elementparser2.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("div", wb1)) {
			try {
				if (e.getAttribute("data-dojo-attach-point") != null
						&& e.getAttribute("data-dojo-attach-point").equals("save")) {
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0510] :Clicking on Save Button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
					break;
				}
			} catch (Exception e2) {
			}
		}
	}
}