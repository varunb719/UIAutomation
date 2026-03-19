package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F413 {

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
		attributeMap.put("SCENARIO", "<Verify that unable to create Profile alert if e-mail template is not available.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F413");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_F413 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F413.",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Detailed Profile Alert E-mail");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Create Alert.  */
		String page = "Profile Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert_POS_GUI_F413");
		alertInfo.put("When","Profile is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		this.objBrowser.setAPIStepMark(1); 
		/**  Create new alert. **/
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		int flag = 0;
//		Browser.getBrowserInstance().getDriverInstance().
//		findElements(By.xpath("//div[@data-dojo-attach-point='emailalerterrors']/div/div"))
		
//		WebElement xpath = Browser.getBrowserInstance().getDriverInstance().
//				findElement(By.xpath("//div[@data-dojo-attach-point='emailalerterrors']/div/div[2]"));
//		if(xpath.getText().contains("Please select an Email Template")) {
//			System.out.println("IF ");
//			flag+=1;
//		}
//		else {
//			System.out.println("Else");
//		}
		
		
		List<WebElement> xpath = Browser.getBrowserInstance().getDriverInstance().
				findElements(By.xpath("//span[contains(@class,'tooltipimg')]"));
			
		for(WebElement s : xpath) {
			if(s.isDisplayed() || s.isEnabled()) {
				try{
					Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
					action.moveToElement(s).perform();
				Browser.getBrowserInstance().delay(1);
				for (WebElement el : ElementParser.accessParser().getListOfElements(
						"div",ElementParser.accessParser().processElementAsForm("TOOLTIPPERRORSPAN").getElementObj())){
					System.out.println(el.getText());
					if(el.getText().equals("Please select an Email Template")){
						flag+=1;
						}
					}
				}catch(Exception e){}
			}	
			
		}
		/********************** End Code- garima *********************************************/
//		label : for (WebElement elem:ElementParser.accessParser().getListOfElements(
//				"span",ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj())){
//			if(elem.getAttribute("class").contains("tooltipimg")){
//				try{
//					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
//					Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
//					action.moveToElement(elem).perform();
//				Browser.getBrowserInstance().delay(1);
//				for (WebElement el : ElementParser.accessParser().getListOfElements(
//						"div",ElementParser.accessParser().processElementAsForm("TOOLTIPPERRORSPAN").getElementObj())){
//					System.out.println(el.getText());
//					if(el.getText().equals("Please select an Email Template")){
//						flag+=1;
//						break label;
//						}
//					}
//				}catch(Exception e){}
//				}
//			}
		if(flag > 0){
			TLM.accessTLM().addReport("[REPORT | Testcase] : unable to create Profile alert if e-mail template is not available.",1,"EQ",1, 1);
			} else { 
				TLM.accessTLM().addReport("[REPORT | Testcase] : unable to create Profile alert if e-mail template is not available.",1,"EQ",0, 1);
				}
		/** Close the popup. */
	    WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",webelementpop)){
	    	try{
	    		if(elem.getAttribute("data-dojo-attach-point").equals("closeButtonNode")){
	    			elem.click();
	    			break;
	    			}
	    	    }catch(Exception e){}
	    }
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F413.", 1);
		/** Restore Default Email Template. */
		List <String> GoldenList2 = new ArrayList<String>();
		GoldenList2.add("Detailed Profile Alert E-mail");
		Alerts.accessAlerts().restoreEmailAlertTemplates(GoldenList2);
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
