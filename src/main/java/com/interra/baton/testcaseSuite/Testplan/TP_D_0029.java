package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_D_0029 {
	public HashMap<String, String> attributeMap;
	@SuppressWarnings("unused")
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	private XmlRpcClient AdminBaton;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton shows the testplan in categorization manner according to the tag while creating testplan alert.");
		attributeMap.put("JIRA_ID", " NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0029");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0029(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0029", 1);
		// Clean Email Queue.
		//		NetworkServices.accessNetworkSer().ClearEMailQueue();
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		// Apply tag to 2 testplans
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Audio Track", "Add");
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Material eXchange Format (MXF) Test Plan",
				"CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);

		// Create testplan alert
		Browser.getBrowserInstance().delay(4);
		Alerts.accessAlerts().selectSpecifiedAlertPage("Test Plan Alerts");
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Create");
		HashMap<String, ArrayList<String>> tagsToselect = new HashMap<String, ArrayList<String>>();
		ArrayList<String> subtags = new ArrayList<String>();
		// Select the testplan
		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "browseBtn");
		WebElement elementtitle=SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		tagsToselect.put("Audio Track", subtags);
		// Select a tag from the bar
		Testplan.accessTestplan().selectTagsfromTagsBar(tagsToselect, 1);
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elementtitle)) {
			if (eleinner.getText().trim().contains("Select Test Plan")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(eleinner).perform();
				break;
			}
		}
		// Validate 2 testplans are listed
		Browser.getBrowserInstance().delay(5);
		SuiteBatonPopUp = null;
		elementtitle=SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		ArrayList<WebElement> tagname = new ArrayList<WebElement>();
		int flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", elementtitle)) {
			if (eleminner.getText().equals("") == false)
				tagname.add(eleminner);
			if (eleminner.getText().contains("Material eXchange Format (MXF) Test Plan")
					|| eleminner.getText().contains("Audio Test Plan")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan listed:" + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		tagname.remove(0);
		TLM.accessTLM().addReport("Report|Testcase]: Both tagged testplans are listed", 1, "EQ", flag, 2);
		TLM.accessTLM().addReport("Report|Testcase]:  Tagged testplans are only listed", 1, "EQ",tagname.size() , 2);
		// Select a testplan
		WebUtility.accessWebUtility().editFormElementForLabel(elementtitle, "Material eXchange Format (MXF) Test Plan","RadioButton", "ON", "Backward");
		elementtitle=SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		Browser.getBrowserInstance().delay(8);
		// Click OK button
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", elementtitle)) {
			if (null != e.getAttribute("data-dojo-attach-point")
					&& e.getAttribute("data-dojo-attach-point").equals("ok")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on OK Button sucessfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Browser.getBrowserInstance().delay(4);
		WebUtility.accessWebUtility().editFormElementForLabel(SuiteBatonPopUp, "Send an E-mail alert","CheckBox", "ON", "Forward");
		SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option",SuiteBatonPopUp )){
			if(elem.getText().equals("Select E-mail ids")){
				elem.click();
				break;
			}
		}
		SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String Xpath = "//span[@data-dojo-attach-point='emailOptions']//following::input[@type='text' and @placeholder='Contact or Mailing list...']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Setting Mail ID", 1);
		ele.click();
	    ele.sendKeys(Values.get("User"));
		for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL", SuiteBatonPopUp)){
			if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		WebElement wb3 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		outer:for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wb3 )){
			Table objTable = new Table(tab);
			int row = objTable.getRowCount();
			int col = objTable.getColCountOfRow(row-1);
			for(int i =0; i<row;i++){
				for(WebElement elem1 : objTable.getElementObjListOfCell(i,1) ){
					String str = "";
					str = str + elem1.getText();
					if(str.contains("Task is Started *"))
					{
						for(int j=0; j<col; j++){
							for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
								try{
									if(null != elem2.getAttribute("class")  &&
											elem2.getAttribute("class").equals("dijitReset dijitMenuItemIconCell")){
										TLM.accessTLM().addReport("Report|Testcase:Selected event", 1,"EQ", WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1:0 ,1);
										break outer;
									}
								}catch(Exception e){}
							}
						}
					}
				}
			}
		}

		Browser.getBrowserInstance().delay(7);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("create");
		// Validate that mail is received
//		String Path=SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton"
//				+ File.separator + "Baton Customer" + File.separator + "JIRA"+File.separator+"Bayerischer Rundfunk"
//				+File.separator+"BTN-28670"+File.separator+"NET-02365 - BR"+File.separator+"151215EXMM00780_P12_FAIL.mxf";
		
	
		String Path= SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive"
		+ File.separator+"BTN"+File.separator+"Upto_2018"+ File.separator + "Bayerischer Rundfunk"+ File.separator + 
		"BTN-28670" + File.separator + "NET-02365 - BR" + File.separator + "151215EXMM00780_P12_FAIL.mxf";
		Folders.accessFolders().scheduleTask(Path, "Material eXchange Format (MXF) Test Plan", "Normal");
		
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try
		{
			if(data.get("Subject").trim().equals("Task alert with report details"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}
		catch(Exception e)  {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Mail Content is Null.",1,"EQ",0, 1);
		}
		taglist.clear();
		taglist.put("Audio Track", "Remove");	
		Testplan.accessTestplan().gotoTestplanPage();
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Material eXchange Format (MXF) Test Plan","CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0029", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		}
}
