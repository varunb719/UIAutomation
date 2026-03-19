package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F202 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that a user can sort  the email templates in ascending/descending order on the basis of Template Name..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F202");
		attributeMap.put("SVN_REVISION", "64784");
	}

	public POS_GUI_F202 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
		public final void executeTestcase() {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F202.", 1);
			/** Delete all Email Alert Template. */
			Alerts.accessAlerts().deleteAllEmailAlertTemplates("OK");
			Browser.getBrowserInstance().delay(2);
			/** Restore all default Email alert Template. */
			List <String> GoldenList2 = new ArrayList<String>();
			GoldenList2.add("Detailed Alert E-mail");
			GoldenList2.add("Task Summary Alert E-mail");
			GoldenList2.add("Short Notification Alert E-mail");
			GoldenList2.add("Detailed Profile Alert E-mail");
			GoldenList2.add("System Alert E-mail"); // Added in 7.4 Baton.
			Alerts.accessAlerts().restoreEmailAlertTemplates(GoldenList2);
			Object [] GoldDes = new Object[]{"With short notification","With report summary enabled","With all report components enabled","With all report components enabled"};
			Object [] GoldAsc = new Object[]{"With all report components enabled","With all report components enabled","With report summary enabled","With short notification"};
			/** Goto Email Alert Template page. */
			Alerts.accessAlerts().gotoEmailAlertTemplatePage();
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("th",wb)){
				if(elem.getText().trim().equals("Description")){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
					}
				}
			/** Get List */
			Object [] str = new Object[]{};
			List <String> list = new ArrayList<String>();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("td",wb)){
				if(elem.getText().contains("With"))
					list.add(elem.getText());
				}
			str = list.toArray();
			/** Compare  */
			int count = 0 ;
			for(int j=0; j<str.length; j++){
				if(GoldAsc[j].equals(str[j]))
					count += 1 ;
				}
			if(count == str.length){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Sorting of all template successfuly. for : ascending" ,1,"EQ",1, 1);
				}else
					TLM.accessTLM().addReport("[REPORT | Testcase] : Sorting of all template successfuly. for : ascending" ,1,"EQ",0, 1);
			/** Goto Email Alert Template page. */
			Alerts.accessAlerts().gotoEmailAlertTemplatePage();
			Browser.getBrowserInstance().delay(3);
			ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb2 = elementparser2.getElementObj();
			/** Get List */
			Object [] str2 = new Object[]{};
			List <String> list2 = new ArrayList<String>();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("td",wb2)){
				if(elem.getText().contains("With"))
					list.add(elem.getText());
				}
			str2 = list2.toArray();
			/** Compare  */
			int count2 = 0 ;
			for(int j=0; j<str2.length; j++){
				if(GoldDes[j].equals(str2[j]))
					count2 += 1 ;
				}
			if(count2 == str2.length){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Sorting of all template successfuly. for : descending" ,1,"EQ",1, 1);
				}else
					TLM.accessTLM().addReport("[REPORT | Testcase] : Sorting of all template successfuly. for : descending" ,1,"EQ",0, 1);
			}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F202.", 1);
		/** Create new Email Template same as Base State.*/
		Alerts.accessAlerts().addEmailAlertTemplate("New Template");
		List<String> Subject = new ArrayList<String>();
		Subject.add("event");
		List<String> Attachments = new ArrayList<String>();
		Attachments.add("PDF");
		Attachments.add("XLS");
		Attachments.add("BVR");
		List<String> Description = new ArrayList<String>();
		Description.add("This is New Template Description.");
		List<String> Template = new ArrayList<String>();
		Template.add("Detailed Report");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Attachments", Attachments);
		data1.put("Description", Description);
		data1.put("Report Template", Template);
        Alerts.accessAlerts().editEmailAlertTemplate("New Template",data1);
		
		}

}

	
