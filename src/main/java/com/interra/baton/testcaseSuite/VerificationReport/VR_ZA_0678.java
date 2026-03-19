package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_ZA_0678 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify if the report gets opened in same tab when clicked on the "
				+ "completed File Name if the check for Do Not Open Verification Report in New Tab.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0678");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_ZA_0678(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_ZA_0678.",1);
		 TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		 ArrayList<String> list = new ArrayList<String>();
		 list.add("CheckBox");
		 list.add("ON");
		 TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>();
		 innermap.put("Do not open Verification Report in new tab", list);
		 map.put("Report Related Settings", innermap);
		 Others.accessOthers().editbatonSystemSettings(map);
		 Browser.getBrowserInstance().delay(10);
		 /**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams1 = new Vector();
		 verifyFileParams1.addElement("Global Test Plan");
		 verifyFileParams1.addElement("");
		 verifyFileParams1.addElement("High");
		 verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash"
				 + "/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vod.mpd");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		 Browser.getBrowserInstance().delay(5);
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				 ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			 if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the search button.",1,"EQ",
						 WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				 break;
				 }
			 }
			for(WebElement e : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())){
				if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled") && e.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))){
					TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button. ",1,	"EQ",
							WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
					break;
				}
			}
		/**
		 * Clicking on the file name.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getText().trim().equals("DASH_vod.mpd")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on the file name. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		 int result = 0;
		 ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB");
		 WebElement wb1  = Elemantparse.getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb1)){
			 try{
				 if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Info"))){
					 elem.click();
					 result = 1;
					 break;
					 }
				 }catch(Exception e){}
			 }
		 TLM.accessTLM().addReport(" Report : report gets opened in same tab when clicked on the completed File Name", 1,"EQ",result,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_ZA_0678.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
//		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
//		 ArrayList<String> list = new ArrayList<String>();
//		 list.add("CheckBox");
//		 list.add("OFF");
//		 TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>();
//		 innermap.put("Do not open Verification Report in new tab", list);
//		 map.put("Report Related Settings", innermap);
//		 Others.accessOthers().editbatonSystemSettings(map);
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		/**Click on Edit Button**/
		for(WebElement ele : ElementParser.accessParser().getListOfElements("span" , 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())){
			if(ele.getText().equals("Edit")){
				TLM.accessTLM().addReport(" [ REPORT | changePassword ] : Click on Edit Button successfully.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Checkbox in front of 'Do not open verification report'**/
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Do not open Verification Report in new tab");
		if(elem != null) {
			TLM.accessTLM().addReport("Checkbox element is found.", 1);
			if(elem.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox element. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
			}
			if(elem.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox element ONCE AGAIN. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		} else {
			TLM.accessTLM().addReport("Checkbox element is found.", 0);
		}
		/**Click on Save Button***/
		for(WebElement ele : ElementParser.accessParser().getListOfElements("span" , 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())){
			if(ele.getText().equals("Save")){
				TLM.accessTLM().addReport(" [ REPORT | changePassword ] : Click on Save Button successfully.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
	}
}
