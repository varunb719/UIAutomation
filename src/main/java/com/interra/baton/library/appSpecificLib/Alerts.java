package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.PostgresUtil;
import com.interra.baton.library.sustainableLib.Table;

public class Alerts {
	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static Alerts objAlerts = null;

	// Class constructor declared here
	private Alerts() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static Alerts accessAlerts() {
		if (objAlerts == null) {
			synchronized (Alerts.class) {
				if (objAlerts == null) {
					objAlerts = new Alerts();
				}
			}
		}
		return objAlerts;
	}
	
	/****************************************************************************************
	 * Go to Alert Page
	 ****************************************************************************************/
	public void gotoAlertsPage() {
		this.objBrowser.objTLM.addReport("ALB [Alerts::gotoAlertsPage] : This API takes you to alerts page.", 1);
		int flag = 0;
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		List<WebElement> elems = null;
		try{
			elems = ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj());
		} catch(Exception e){
			Browser.getBrowserInstance().delay(8);
			elems = ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj());
		}
		for (WebElement elem : elems) {
			if (elem.getText().trim().equals("Alerts")) {
				//WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals("Planner/Alerts")) {
						TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						SuiteUtility.accessSuiteUtility().waitForPageLoading();
						flag = 1 ;
						break;
						}
					}
				if(flag == 1 )
					break;
				}
			}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
	}
	
	/****************************************************************************************
	 * Go to Email Alert Template Page.
	 ****************************************************************************************/
	public void gotoEmailAlertTemplatePage() {
		this.objBrowser.objTLM.addReport("ALB [Alerts::gotoEmailAlertTemplatePage] : This API takes you to Email alert template page.", 1);
		int flag = 0;
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Alerts")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				Browser.getBrowserInstance().delay(3);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals("Planner/Alerts/EmailAlertTemplates")) {
						TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag = 1 ;
						SuiteUtility.accessSuiteUtility().waitForPageLoading();
						break;
						}
					}
				if(flag == 1 )
					break;
				}
			}
		
	}
	
	
	/****************************************************************************************
	 * This API Add an Alert. 
	 ****************************************************************************************/
public void addAlerts(String Page,HashMap<String,String> alertInfo){
	/**********************************************************************************
	 * <This API Add an Alert.>
	 * 
	 * Parameter :  String page = "Test Plan Alerts";
     *		        HashMap<String,String> alertInfo = new HashMap<String,String>();
     *	         	alertInfo.put("Name","New1");
     *              alertInfo.put("Test Plan","AVC-I 100 in MXF - 720p50");
     *	        	alertInfo.put("When","File is verified with Warnings,Task is Started");
 *	         	alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id,btnreg11@nda.interrasystems.com");
     *      		alertInfo.put("Using Template","Short Notification Alert E-mail");
     *	         	alertInfo.put("Send a TCP Message","ON,192.168.5.112,1729");
     *              alertInfo.put("Send a UDP Message","ON,192.168.5.112,1234");
     *      		alertInfo.put("Send an HTTP Message","ON,http://192.168.5.112");
     *	        	alertInfo.put("Send this alert for tasks scheduled by","All Users");
     *
     * Calling : Alerts.accessAlerts().addAlerts(page, alertInfo);
	 *****************************************************************************************/
	if(master.UI_REST=="UI") {
		try{
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") &&
						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					Browser.getBrowserInstance().delay(2);
					if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
						element.sendKeys(Keys.chord(Keys.CONTROL, "-"));
	    			}else{
	    				element.sendKeys(Keys.CONTROL + "-");
	    				}
					break;
					}
				}
			}catch(Exception e){}
		if(alertInfo.containsKey("Send an E-mail alert")){
			if(alertInfo.get("Send an E-mail alert").contains("Select a group")){
				this.addAlertsWithGroup(Page, alertInfo);
				} else {
					this.addAlertsWithEmail(Page, alertInfo);
					}
			} else {
				this.addAlertsWithEmail(Page, alertInfo);
				}
		Browser.getBrowserInstance().delay(2);
		try{
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") &&
						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					Browser.getBrowserInstance().delay(2);
					if(Browser.getBrowserInstance().getBrowserName().contains("chrome")){
						element.sendKeys(Keys.chord(Keys.CONTROL, "0"));
	    			}else{
	    				element.sendKeys(Keys.CONTROL + "0");
	    				}
					break;
					}
				}
			}catch(Exception e){}
	}
	else if( master.UI_REST == "REST") {
		RestApiCaller.accessRestApiCaller().createAlert(Page, alertInfo);
	}
	}
/****************************************************************************************
 * This API Add an Alert. 
 ****************************************************************************************/
private void  addAlertsWithEmail(String Page,HashMap<String,String> alertInfo){
	/**********************************************************************************
	 * <This API Add an Alert.>
	 * 
	 * Parameter :  String page = "Test Plan Alerts";
     *		        HashMap<String,String> alertInfo = new HashMap<String,String>();
     *	         	alertInfo.put("Name","New1");
     *              alertInfo.put("Test Plan","AVC-I 100 in MXF - 720p50");
     *	        	alertInfo.put("When","File is verified with Warnings,Task is Started");
     *	         	alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
     *      		alertInfo.put("Using Template","Short Notification Alert E-mail");
     *	         	alertInfo.put("Send a TCP Message","ON,192.168.5.112,1729");
     *              alertInfo.put("Send a UDP Message","ON,192.168.5.112,1234");
     *      		alertInfo.put("Send an HTTP Message","ON,http://192.168.5.112");
     *	        	alertInfo.put("Send this alert for tasks scheduled by","All Users");
     *
     * Calling : Alerts.accessAlerts().addAlerts(page, alertInfo);
	 *****************************************************************************************/
	this.objBrowser.objTLM.addReport("ALB [Alerts::addAlerts] : This API add alert", 1);
	/*goto specified alert page*/ 
	this.selectSpecifiedAlertPage(Page);   
	/*Click on HOme drop down button*/
	Browser.getBrowserInstance().delay(3);
	for (WebElement element:ElementParser.accessParser().getListOfElements(
			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
			element.click();
			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
		}
	}
	/*Click on create button*/
	Browser.getBrowserInstance().delay(3);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	// Black Theme chane 
	//WebUtility.accessWebUtility().selectFormButton(null, "Create");
	SuiteUtility.accessSuiteUtility().clickOnDivWithText("Create");
	/******************************************************/
	ElementParser PopUpParser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
	WebElement wb2 = PopUpParser.getElementObj();
	/** Radio button. */
	if(alertInfo.containsKey("Send this alert for tasks scheduled by")){
		if(alertInfo.get("Send this alert for tasks scheduled by").equals("Current User")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb2 )){
				try{
					if(elem.getAttribute("data-dojo-attach-point") != null && 
							elem.getAttribute("data-dojo-attach-point").equals("currentUser")){
						elem.click();
						break;
						}
					}catch(Exception e){ }
				}
			}
		if(alertInfo.get("Send this alert for tasks scheduled by").equals("All Users")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb2 )){
				try{
					if(elem.getAttribute("data-dojo-attach-point") != null && 
							elem.getAttribute("data-dojo-attach-point").equals("allUsers")){
						elem.click();
						break;
						}
					}catch(Exception e){ }
				}
			}
		}
	/** Check box button. */
	int check = 0 ;
	for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb2 )){
		try{
			if(elem.getAttribute("class").equals("dijitReset dijitCheckBoxInput") &&
					elem.getAttribute("type").equals("checkbox")){
				check++;
				switch(check){
				case 1 : if(alertInfo.containsKey("Send an E-mail alert")){
					         if(alertInfo.get("Send an E-mail alert").contains("ON")){
					        	 elem.click();
					        	 }
					         }
				break;
				case 2 : if(alertInfo.containsKey("Send a TCP Message")){
					         if(alertInfo.get("Send a TCP Message").contains("ON")){
					        	 elem.click();
     			        	 }
     			         }  
				break;
			case 3 : if(alertInfo.containsKey("Send a UDP Message")){
		                 if(alertInfo.get("Send a UDP Message").contains("ON")){
		                	 elem.click();
		                	 }
		                 } 
				break;
			case 4 : if(alertInfo.containsKey("Send an HTTP Message")){
		                 if(alertInfo.get("Send an HTTP Message").contains("ON")){
		                	 elem.click();
		                	 }
		                 } 
				break;
			default : System.out.println("Some error occures. ");
			
			}
		}
		}catch(Exception e){}
	}
	/** Select Option. */
	if(alertInfo.containsKey("Test Plan")){
		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "browseBtn");
		WebElement elementtitle=SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		if(alertInfo.get("Test Plan").contains(":")){
			this.clickonRadioButtonTestPlan(elementtitle,alertInfo.get("Test Plan").split(":")[0],alertInfo.get("Test Plan").split(":")[1]);
		}else{
			this.clickonRadioButtonTestPlan(elementtitle, alertInfo.get("Test Plan"));
		}
		elementtitle=SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		WebUtility.accessWebUtility().selectPopupFormButton(elementtitle, "ok");
		
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("option",wb2 )){
//			if(elem.getText().equals(alertInfo.get("Test Plan"))){
//				elem.click();
//				break;
//				}
//			}
		}
		if (alertInfo.containsKey("Using Template")) {
			ElementParser PopUpParser4 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
					PopUpParser4.getElementObj())) {
				if (elem.getText().equals("Detailed Alert E-mail") || elem.getText().equals("New Template")|| elem.getText().equals("Detailed Profile Alert E-mail")) {
					elem.click();
					break;
				}
			}
			Browser.getBrowserInstance().delay(2);
			try {
				ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				WebElement wb3 = PopUpMenu.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb3)) {
					if (elem.getText().trim().equals(alertInfo.get("Using Template"))) {
						elem.click();
						break;
					}
				}
			} catch (Exception e) {
				System.out.println("Alert menu popup not found");
			}
		}
	if(alertInfo.containsKey("Send an E-mail alert")){
		if(alertInfo.get("Send an E-mail alert").contains("Enter an e-mail id")){
   		 for(WebElement elem : ElementParser.accessParser().getListOfElements("option",wb2 )){
   			 if(elem.getText().equals("Select E-mail ids")){
   				 elem.click();
   				break;
   				 }
   			 }
   		 }
	}
	/*Enter values*/
	int text = 0 ;
	ElementParser PopUpParser4 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		WebElement wb4 = PopUpParser4.getElementObj();
	for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb4 )){
		try{
		if( elem.getAttribute("type").equals("text") && elem.getAttribute("title").equals("") 
				&& (!elem.getAttribute("value").contains("Χ")) && (!elem.getAttribute("value").contains("▼"))){
			if(elem.isDisplayed()){
				++text;
			}
			else{
				continue;
			}
			switch(text){
			case 1 : if(alertInfo.containsKey("Name")){
						elem.clear();
						elem.sendKeys(alertInfo.get("Name"));
						}
				break;
			case 2 :  if(alertInfo.containsKey("Send an E-mail alert")){
				          if(alertInfo.get("Send an E-mail alert").contains("Enter an e-mail id")){
				        	  TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send an E-mail alert").split(",")[2] +" as Emai ID",
				        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send an E-mail alert").split(",")[2]), 1);
				        	  }
				          }
				break;
			case 3 : if(alertInfo.containsKey("Send a TCP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a TCP Message").split(",")[1] +" as TCP  Address",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a TCP Message").split(",")[1]), 1);
				         }
				break;
			case 4 : if(alertInfo.containsKey("Send a TCP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a TCP Message").split(",")[2] +" as TCP  Port",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a TCP Message").split(",")[2]), 1);
				          }
				break;
			case 5 : if(alertInfo.containsKey("Send a UDP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a UDP Message").split(",")[1] +" as UDP  Address",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a UDP Message").split(",")[1]), 1);
				         }
				break;
			case 6 : if(alertInfo.containsKey("Send a UDP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a UDP Message").split(",")[2] +" as UDP  Port",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a UDP Message").split(",")[2]), 1);
				         }
				break;
			case 7 : if(alertInfo.containsKey("Send an HTTP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send an HTTP Message").split(",")[1] +" as HTTP  Address",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send an HTTP Message").split(",")[1]), 1);
				         }
				break;
			default : 
			
			}
			
		}
		}catch(Exception e){}
		
	}
	if(alertInfo.containsKey("When")){
		for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL", wb4)){
			if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		WebElement wb3 = PopUpMenu.getElementObj();
		for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wb3 )){
			Table objTable = new Table(tab);
			try{
				int row = objTable.getRowCount();
				int col = objTable.getColCountOfRow(row-1);
				for(int i =0; i<row;i++){
					for(WebElement elem1 : objTable.getElementObjListOfCell(i,1) ){
						String str = "";
						if(elem1.getText().contains("*")){
							str = str + elem1.getText().replace(" *", "");
						}else{
							str = str + elem1.getText();
						}
						if( alertInfo.get("When").contains(str)){
							for(int j=0; j<col; j++){
								for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
									try{
										if(null != elem2.getAttribute("class")  &&
												elem2.getAttribute("class").equals("dijitReset dijitMenuItemIconCell")){
											WebUtility.accessWebUtility().clickElement(elem2);
											break;
												}
											}catch(Exception e){}
										}
									}
								}
							}
						}
					}catch(Exception e){}
			}
		WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Name *", "NONE", "NONE", "Forward");
	}
	
	/*Click on create button. Required double click*/
	ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
	WebElement wb5 = PopUpMenu.getElementObj();
	for(WebElement elem : ElementParser.accessParser().getListOfElements("a",wb5 )){
		try{
			if(elem.getText().equals("Create")){
				Browser.getBrowserInstance().delay(3);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Create Button sucessfully",1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(3);
				try{
					elem.click();
					Browser.getBrowserInstance().delay(3);
				} catch(Exception e){
					}
				break;
				}
			}catch(Exception e){}
		}
		Browser.getBrowserInstance().delay(3);
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1)){
    		return;
    	}
		WebElement popupElement = null;
		Browser.getBrowserInstance().delay(1);
		for (WebElement el : CommonUtility.getListOfElements("BATON_POPUP")) {
			if (el.isDisplayed()) {
				popupElement = el;
				break;
			}
		}
		if (popupElement != null) {
			TLM.accessTLM().addReport("[ALERTS | API ] : closing the popup. ", 1);
			SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		}
		Browser.getBrowserInstance().delay(3);
	}


/****************************************************************************************
 * This API Add an Alert. 
 ****************************************************************************************/
private void  addAlertsWithGroup(String Page,HashMap<String,String> alertInfo){
	/**********************************************************************************
	 * <This API Add an Alert.>
	 * 
	 * Parameter :  String page = "Test Plan Alerts";
     *		        HashMap<String,String> alertInfo = new HashMap<String,String>();
     *	         	alertInfo.put("Name","New1");
     *              alertInfo.put("Test Plan","AVC-I 100 in MXF - 720p50");
     *	        	alertInfo.put("When","File is verified with Warnings,Task is Started");
     *	         	alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
     *      		alertInfo.put("Using Template","Short Notification Alert E-mail");
     *	         	alertInfo.put("Send a TCP Message","ON,192.168.5.112,1729");
     *              alertInfo.put("Send a UDP Message","ON,192.168.5.112,1234");
     *      		alertInfo.put("Send an HTTP Message","ON,http://192.168.5.112");
     *	        	alertInfo.put("Send this alert for tasks scheduled by","All Users");
     *
     * Calling : Alerts.accessAlerts().addAlerts(page, alertInfo);
	 *****************************************************************************************/
	this.objBrowser.objTLM.addReport("ALB [Alerts::addAlerts] : This API add alert", 1);
	/*goto specified alert page*/
	this.selectSpecifiedAlertPage(Page);
	/*Click on HOme drop down button*/
	Browser.getBrowserInstance().delay(3);
	for (WebElement element:ElementParser.accessParser().getListOfElements(
			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
			element.click();
			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
		}
	}
	/*Click on create button*/
	Browser.getBrowserInstance().delay(3);
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	WebUtility.accessWebUtility().selectFormButton(null, "Create");
	/******************************************************/
	ElementParser PopUpParser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
	WebElement wb2 = PopUpParser.getElementObj();
	/** Radio button. */
	if(alertInfo.containsKey("Send this alert for tasks scheduled by")){
		if(alertInfo.get("Send this alert for tasks scheduled by").equals("Current User")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb2 )){
				try{
					if(elem.getAttribute("data-dojo-attach-point").equals("currentUser")){
						elem.click();
						break;
						}
					}catch(Exception e){ }
				}
			}
		if(alertInfo.get("Send this alert for tasks scheduled by").equals("All Users")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb2 )){
				try{
					if(elem.getAttribute("data-dojo-attach-point").equals("allUsers")){
						elem.click();
						break;
						}
					}catch(Exception e){ }
				}
			}
		}
	/** Check box button. */
	int check = 0 ;
	for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb2 )){
		try{
			if(elem.getAttribute("class").equals("dijitReset dijitCheckBoxInput") &&
					elem.getAttribute("type").equals("checkbox")){
				check++;
				switch(check){
				case 1 : if(alertInfo.containsKey("Send an E-mail alert")){
					         if(alertInfo.get("Send an E-mail alert").contains("ON")){
					        	 elem.click();
					        	 }
					         }
				break;
				case 2 : if(alertInfo.containsKey("Send a TCP Message")){
					         if(alertInfo.get("Send a TCP Message").contains("ON")){
					        	 elem.click();
     			        	 }
     			         }  
				break;
			case 3 : if(alertInfo.containsKey("Send a UDP Message")){
		                 if(alertInfo.get("Send a UDP Message").contains("ON")){
		                	 elem.click();
		                	 }
		                 } 
				break;
			case 4 : if(alertInfo.containsKey("Send an HTTP Message")){
		                 if(alertInfo.get("Send an HTTP Message").contains("ON")){
		                	 elem.click();
		                	 }
		                 } 
				break;
			default : System.out.println("Some error occures. ");
			
			}
		}
		}catch(Exception e){}
	}
	/** Select Option. */
	if(alertInfo.containsKey("Test Plan")){
		
		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "browseBtn");
		WebElement elementtitle=SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		if(alertInfo.get("Test Plan").contains(":")){
			this.clickonRadioButtonTestPlan(elementtitle,alertInfo.get("Test Plan").split(":")[0], 
					alertInfo.get("Test Plan").split(":")[1]);
		}else{
			this.clickonRadioButtonTestPlan(elementtitle, alertInfo.get("Test Plan"));
		}
		WebUtility.accessWebUtility().selectPopupFormButton(elementtitle, "okBtn");
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("option",wb2 )){
//			if(elem.getText().equals(alertInfo.get("Test Plan"))){
//				elem.click();
//				break;
//				}
//			}
		}
	if(alertInfo.containsKey("Using Template")){
		ElementParser PopUpParser4 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",PopUpParser4.getElementObj() )){
			if (elem.getText().equals("Detailed Alert E-mail") || elem.getText().equals("New Template")|| elem.getText().equals("Detailed Profile Alert E-mail")) {
				elem.click();
				break;
				}
			}
		Browser.getBrowserInstance().delay(2);
		ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		WebElement wb3 = PopUpMenu.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td",wb3 )){
			if(elem.getText().trim().equals(alertInfo.get("Using Template"))){
				elem.click();
				break;
				}
			}
		}
	if(alertInfo.containsKey("Send an E-mail alert")){
         if(alertInfo.get("Send an E-mail alert").contains("Select a group")){
        	 for(WebElement elem : ElementParser.accessParser().getListOfElements("option",wb2 )){
 				if(elem.getText().equals("Select a group")){
 					elem.click();
 					break;
 					}
 				}
        	 }
        ElementParser PopUpParser3 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
 		WebElement wb3 = PopUpParser3.getElementObj();
 		for(WebElement elem : ElementParser.accessParser().getListOfElements("option ",wb3 )){
				if(elem.getText().equals(alertInfo.get("Send an E-mail alert").split(",")[2])){
					elem.click();
					break;
					}
				}
         }
	/*Enter values*/
	int text = 0 ;
	ElementParser PopUpParser4 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
		WebElement wb4 = PopUpParser4.getElementObj();
	for(WebElement elem : ElementParser.accessParser().getListOfElements("input",wb4 )){
		try{
			if( elem.getAttribute("type").equals("text") && elem.getAttribute("title").equals("") 
					&& (!elem.getAttribute("value").contains("Χ")) && (!elem.getAttribute("value").contains("▼"))){
			++text;
			switch(text){
			case 1 : if(alertInfo.containsKey("Name")){
						elem.clear();
						elem.sendKeys(alertInfo.get("Name"));
						}
				break;
			case 2 :  if(alertInfo.containsKey("Send an E-mail alert")){
				          if(alertInfo.get("Send an E-mail alert").contains("Enter an e-mail id")){
				        	  TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send an E-mail alert").split(",")[2] +" as Emai ID",
				        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send an E-mail alert").split(",")[2]), 1);
				        	  }
				          }
				break;
			case 3 : if(alertInfo.containsKey("Send a TCP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a TCP Message").split(",")[1] +" as TCP  Address",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a TCP Message").split(",")[1]), 1);
				         }
				break;
			case 4 : if(alertInfo.containsKey("Send a TCP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a TCP Message").split(",")[2] +" as TCP  Port",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a TCP Message").split(",")[2]), 1);
				          }
				break;
			case 5 : if(alertInfo.containsKey("Send a UDP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a UDP Message").split(",")[1] +" as UDP  Address",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a UDP Message").split(",")[1]), 1);
				         }
				break;
			case 6 : if(alertInfo.containsKey("Send a UDP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send a UDP Message").split(",")[2] +" as UDP  Port",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send a UDP Message").split(",")[2]), 1);
				         }
				break;
			case 7 : if(alertInfo.containsKey("Send an HTTP Message")){
				TLM.accessTLM().addReport(" [ REPORT | addAlerts ] : Enter " + alertInfo.get("Send an HTTP Message").split(",")[1] +" as HTTP  Address",
	        			  1, "EQ", WebUtility.accessWebUtility().setElementText(elem, alertInfo.get("Send an HTTP Message").split(",")[1]), 1);
				         }
				break;
			default : 
			
			}
			
		}
		}catch(Exception e){}
		
	}
	if(alertInfo.containsKey("When")){
		for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL", wb4)){
			if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		WebElement wb3 = PopUpMenu.getElementObj();
		for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wb3 )){
			Table objTable = new Table(tab);
			try{
				int row = objTable.getRowCount();
				int col = objTable.getColCountOfRow(row-1);
				for(int i =0; i<row;i++){
					for(WebElement elem1 : objTable.getElementObjListOfCell(i,1) ){
						String str = "";
						if(elem1.getText().contains("*")){
							str = str + elem1.getText().replace(" *", "");
						}else{
							str = str + elem1.getText();
						}
						if( alertInfo.get("When").contains(str)){
							for(int j=0; j<col; j++){
								for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
									try{
										if(null != elem2.getAttribute("class")  &&
												elem2.getAttribute("class").equals("dijitReset dijitMenuItemIconCell")){
											WebUtility.accessWebUtility().clickElement(elem2);
												}
											}catch(Exception e){}
										}
									}
								}
							}
						}
					}catch(Exception e){}
			}
		WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Name *", "NONE", "NONE", "Forward");
	}
	
	/*Click on create button. Required double click*/
	ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
	WebElement wb5 = PopUpMenu.getElementObj();
	for(WebElement elem : ElementParser.accessParser().getListOfElements("a",wb5 )){
		try{
			if(elem.getText().equals("Create")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Create Button sucessfully",1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(2);
				try{
					elem.click();
				} catch(Exception e){
					
				}
				break;
				}
			}catch(Exception e){}
		}
	
	}


	
	/****************************************************************************************
	 * CHECK EXISTENCE OF A ALERT
	 ****************************************************************************************/
	public boolean isAlertExists(String Name) {
		/********************************************************************************************
		 * <This API return true if Alert is exist and not than false.> 
		 * 
		 * Parameters : Checker Name : "192.168.5.112"
		 *
		 * Calling : Checkers.accessCheckers().isCheckersServerExists("192.168.5.112");
		 * 
		 *********************************************************************************************/
		if(master.UI_REST ==  "UI") {
			this.objBrowser.objTLM.addReport("ALB [Checker :: isAlertsServerExists] : This API return true if checker is exist and not than false.", 1);
			this.gotoAlertsPage();
			int AlertExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(Name);
			if(AlertExist == 1) {
				this.objBrowser.objTLM.addReport("[ REPORT | isAlertsServerExists ] : Alert is exists...", 1);
				return true;			
			}else {
				this.objBrowser.objTLM.addReport("[ REPORT | isAlertsServerExists ] : Alert is not exists...", 1);
				
			}
		}
		else if(master.UI_REST == "REST") {
			 String alertID = RestApiCaller.accessRestApiCaller().getIdOfGivenAlert(Name);
			 if(alertID != null ) {
				 return true;
			 }
			 else {
				 return false;
			 }
	
		}
		
		return false;

	}
	
	public boolean isAlertEmailTemplateExists(String Name) {
		/********************************************************************************************
		 * <This API return true if Alert Email Template is exist and not than false.> 
		 * 
		 * Parameters : Alert Email Template Name : "Task Summary Alert E-mail"
		 *
		 * Calling : Alerts.accessCheckers().isAlertEmailTemplateExists("Task Summary Alert E-mail");
		 * 
		 *********************************************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Checker :: isAlertEmailTemplateExists] : This API return true if Alert Email Template is exist and not than false.", 1);
		this.gotoEmailAlertTemplatePage();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
		for(WebElement elem : elemList){
			if(elem.getText().trim().equals(Name)){
				this.objBrowser.objTLM.addReport("[ REPORT | isAlertEmailTemplateExists ] : Alert Email Template is exists...", 1);
				return true;
				}
			}
		return false;
	}
	
	
	public HashMap<String, String> isAlertExists(List<String> Name) {
		/********************************************************************************************
		 * <This API HashMap which contain all data regarding alert existence.> 
		 * 
		 * Parameters : Alerts Name List : 
		 *
		 * Calling : Alerts.accessCheckers().isAlertExists(Name);
		 * 
		 *********************************************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Checker :: isAlertsServerExists] : This API HashMap which contain all data regarding alert existence.", 1);
		HashMap<String, String> AlertExistence = new HashMap<String, String>();
		int flag = 0;
		this.gotoAlertsPage();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
		for(String alert : Name){
			flag = 0;
			for(WebElement elem : elemList){
				if(elem.getText().trim().equals(alert)){
					AlertExistence.put(alert, "True");
					this.objBrowser.objTLM.addReport("[ REPORT | isAlertsServerExists ] : "+ alert +" is exists...", 1);
					flag = 1;
					break;
				}
			}
			if(flag == 0){
				this.objBrowser.objTLM.addReport("[ REPORT | isAlertsServerExists ] : "+ alert +" not exists...", 1);
				AlertExistence.put(alert, "False");
			}
		}
		return AlertExistence;
	}
	
	
	private void clickOnMessageCheckbox(WebElement wbObj , String value){
		for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wbObj )){
			Table objTable = new Table(tab);
			for(WebElement ele : objTable.getElementObjListOfCell(0, 0) ){
				if(ele.getText().equalsIgnoreCase(value)){
					try{
						int row = objTable.getRowCount();
						int col = objTable.getColCountOfRow(row-1);
						for(int i =0; i<row;i++){
							for(int j=0; j<col; j++){
								for(WebElement elem1 : objTable.getElementObjListOfCell(i,0) ){
									if(elem1.getText().equalsIgnoreCase(value)){
										for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
											if(elem2.getTagName().equals("input") && elem2.getAttribute("role").equals("checkbox")){
												WebUtility.accessWebUtility().clickElement(elem2);
												return ;
											}
										}
									}
								}
							}
						}
					}catch(Exception e){}
				}
			}
		}
	}
	
	private void clickOnMessageCheckboxOff(WebElement wbObj , String value){
		for(WebElement tr : ElementParser.accessParser().getListOfElements("tr",wbObj )){
			System.out.println(tr.getText());
			if(tr.getText().contains(value)){
				for(WebElement celem : ElementParser.accessParser().getListOfElements("ALL", tr)){
					System.out.println(celem.getText());
					if(celem.getTagName().equals("input")){
						if(celem.getAttribute("type") != null && celem.getAttribute("type").equals("checkbox")){
							if(celem.isSelected()){
								WebUtility.accessWebUtility().clickElement(celem);
								return;
							}
						}
					}
				}
			}
			
		}
	}
	
	/****************************************************************************************
	 * Go To specified Alert Page. 
	 ****************************************************************************************/
	public int selectSpecifiedAlertPage(String Page){
		/********************************************************************************************
		 * <This API takes user to specified Alert Page. 
		 * 
		 * Parameters : "Task Alerts" , "Test Plan Alerts", "Watch Folder Alerts", "System Alerts".
		 * 
		 * Calling : Alerts.accessCheckers().selectSpecifiedAlertPage("Task Alerts");
		 *********************************************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Alerts::selectSpecifiedAlertPage] : This API takes user to specified Alert Page.", 1);
		this.gotoAlertsPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)){
			try{
				if(elem.getAttribute("title").contains(Page)){
					TLM.accessTLM().addReport(" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "+ Page,1,
							"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					return 1;
					}
				}catch(Exception e){}
			}
		return 0;
		}
	
	/****************************************************************************************
	 * Click on drop down and select the required option on alert drop down.
	 ****************************************************************************************/
	private void selectoptionfromAlertssDropDown(String menuitem){
		/*************************************************************
		 * <Click on drop down and select the required option on alert drop down.>
		 * 
		 * Parameter : "menuitem" = "Planner/Alerts/Alerts"
		 * 		 
		 * Calling : this.selectoptionfromAlertssDropDown("Planner/Alerts/Alerts");
		 *************************************************************/
		int flag = 0;
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Alerts")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag = 1 ;
						break;
						}
					}
				if(flag == 1 )
					break;
				}
			}
		}
	
	
	/****************************************************************************************
	 * This API enable and disable the required Alert. 
	 ****************************************************************************************/
	public void enableDisableAlert(List<String> alertList , String function) {
		/*************************************************************************
		 * <This API enable and disable the required Alert. >
		 * 
		 * Parameter :  HashMap <String,List<String>> value1 = new HashMap <String,List<String>> ();
		 *              List<String> list1 = new ArrayList<String>();
		 *              list1.add("Alert 1");
		 *              value1.put("Task Alerts",list1);
		 * 
		 * Calling : Alerts.accessAlerts().enableDisableAlert(value1,"Enable");
		 **************************************************************************/
		if(master.UI_REST == "UI") {
			this.objBrowser.objTLM.addReport("ALB [Alerts::enableDisableAlert] : This API enable and disable the required Alert. ", 1);
			/* Goto Alert Page. */
			this.gotoAlertsPage();
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			for(String alert : alertList){
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				WebUtility.accessWebUtility().editFormElementForLabel(wb, alert, "CheckBox", "ON","Backward");
			}
			if(function.equalsIgnoreCase("Enable")){
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)) {
					if(elem.getText().trim().equalsIgnoreCase("Enable")){
						TLM.accessTLM().addReport(" [ REPORT | enableDisableAlert ] : Clicked on [ "+function +" as ] Button... ", 1, "EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
			if(function.equalsIgnoreCase("Disable")){
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)) {
					if (elem.getAttribute("class").equals("arrowicon")) {
						TLM.accessTLM().addReport(" [ REPORT | enableDisableAlert ] : Clicked on [ "+function +" as ] Button... ", 1, "EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						for (WebElement ele : ElementParser.accessParser().getListOfElements("a",wb)) {
							if (ele.getText().trim().equalsIgnoreCase("Disable")) {
								TLM.accessTLM().addReport(" [ REPORT | enableDisableAlert ] : Clicked on " + ele.getText()	+ " Button... ",1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
								break outer;
								}
							}
						}
					}
				}
		}else if(master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().performActionOnMultipleAlert(alertList, function);

			this.gotoAlertsPage();
			
		}
		}
	
	/*********************************************************************
	 * This API deleted all required Alerts.
	 *********************************************************************/
	public void deleteAlert(List<String> value , String option) {
		/*************************************************************************
		 * <This API deleted all required Alerts.>
		 * 
		 * Parameter :  List<String> list1 = new ArrayList<String>();
		 *              list1.add("Alert 1");
		 *               
		 * Calling : Alerts.accessAlerts().deleteAlert(value1, "OK");
		 **************************************************************************/
		if(master.UI_REST == "UI") {
			this.objBrowser.objTLM.addReport("ALB [Alerts::deleteAlert] : This API deleted all required Alerts.", 1);
			/* Goto Alert Page. */
			this.gotoAlertsPage();
			/*Click on HOme drop down button*/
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
			for(String alert : value){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, alert, "CheckBox", "ON","Backward");
			}
			/* Click on Delete Button. */
			// Black Theme CHange
			//TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Delete Button successfully... ", 1, "EQ",WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Delete Button successfully... ", 1, "EQ",SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete") == 1 ? 1 : 0, 1);
			
			/* Click on delete ok and Cancel  */
			WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			if(option.equalsIgnoreCase("Ok") ){
				TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on OK Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
			}else if(option.equalsIgnoreCase("Cancel")){
			TLM.accessTLM().addReport(" [ REPORT o| deleteAlert ] : Click on Cancel Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "cancelButton") == 1 ? 1 : 0, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Wrong Argument is passed.", 1, "EQ",0, 1);
			}

		}else if(master.UI_REST == "REST") { 
//			for (String alertName : value ) {
//				RestApiCaller.accessRestApiCaller().deleteSingleAlert(alertName, option);
//			}
			RestApiCaller.accessRestApiCaller().deleteMultipleAlerts(value,option);
		}
	}
	
	/****************************************************************
	 * This API Copy a alert.
	 *****************************************************************/
	public void copyAlert(String AlertPage,String OldAlert ,String NewAlert ,String option) {
		/*******************************************************************************************
		 * <This API Copy a alert.> 
		 * 
		 * Parameters : AlertPage : "Task Alerts" , option : "OK" and "Cancel"
		 * 
		 * Calling : Alerts.accessCheckers().copyAlert("Task Alerts", "Alert 1" , "NewAlert" , "OK");
		 ********************************************************************************************/
		if(master.UI_REST == "UI") {
			this.objBrowser.objTLM.addReport("ALB [Alerts::copyAlert] : This API Copy a alert.", 1);
			/* Goto Checker Server Page. */
			this.selectSpecifiedAlertPage(AlertPage);
			/*Click on search button*/
			Browser.getBrowserInstance().delay(3);
			List<WebElement> list = new ArrayList<WebElement>();
			list = ElementParser.accessParser().getListOfElements("input",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
			for (WebElement web : list) {
				WebUtility.accessWebUtility().clickElement(web);
				}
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
			WebUtility.accessWebUtility().editFormElementForLabel(wb, OldAlert, "CheckBox", "ON","Backward");
			/* Click on Copy Button. */
			TLM.accessTLM().addReport(" [ REPORT | copyAlert ] : Click on Copy Button successfully... ", 1, "EQ",WebUtility.accessWebUtility().selectFormButton(null, "Copy") == 1 ? 1 : 0, 1);
			/* Click on delete ok and Cancel  */
			WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			WebUtility.accessWebUtility().editFormElementForLabel(popup, "Name", "Edit", NewAlert,"Forward");
			if(option.equalsIgnoreCase("Ok") ){
				TLM.accessTLM().addReport(" [ REPORT | copyAlert ] : Click on OK Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "OK") == 1 ? 1 : 0, 1);
			}else if(option.equalsIgnoreCase("Cancel") ){
				TLM.accessTLM().addReport(" [ REPORT | copyAlert ] : Click on Cancel Button successfully... ", 1, "EQ",
						WebUtility.accessWebUtility().selectPopupFormButton(popup, "Cancel") == 1 ? 1 : 0, 1);
			}else{
				this.objBrowser.objTLM.addReport("ALB [Alerts::copyAlert] : Wrong argument is passed for OPtion.", 1,"EQ",0,1);
			}
		}
		else if(master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().performActionOnSingleAlert(AlertPage, OldAlert , NewAlert , option);
		}
			// TODO Check toaster Messages. for validation.
	}
	
	/***********************************************************
	 * Delete All Alerts.
	 ***********************************************************/
	public void deleteAllAlerts(String option) {
		/***********************************************************************
		 * <This API delete all alerts.>
		 * 
		 * Parameter : No parameter
		 * 
		 * Calling : Alerts.accessAlerts().deleteAllAlerts();
		 */
		if(master.UI_REST == "UI") {
			this.objBrowser.objTLM.addReport("ALB [Alerts::deleteAllAlerts] : This API delete all alerts.", 1);
			this.gotoAlertsPage();
			Browser.getBrowserInstance().delay(3);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "#", "CheckBox", "ON","Backward");
			WebElement wb1 = elementparser.getElementObj();
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Delete Button successfully... ", 1, "EQ",WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
			/* Click on delete ok and Cancel  */
			WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			if(option.equalsIgnoreCase("Ok") ){
				TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on OK Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
			}else if(option.equalsIgnoreCase("Cancel")){
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Cancel Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "cancelButton") == 1 ? 1 : 0, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Wrong Argument is passed.", 1, "EQ",0, 1);
			}
		}
		else if(master.UI_REST == "REST"){
//			List<Object> alertIds = (List<Object>) RestApiCaller.accessRestApiCaller().getListofAllAlerts("id");
//			
//
//			for (Object id : alertIds) {
//			    System.out.println("Alert ID: " + id);
//			}
//			RestApiCaller.accessRestApiCaller().deleteMultipleAlerts(option);
		}
	}
	
	/*********************************
	 * Add new Email Alert template
	 * ********************************/
	public void addEmailAlertTemplate(String EmailTemplateName){
		/***************************************************************************
		 * Function for addEmailAlertTemplate
		 * ReportTemplateName : EmailTemplateName name which you want to add as new Email template
		 * Usage as :  Alerts.accessAlerts().addEmailAlertTemplate("ABC");
		 ***************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | addEmailAlertTemplate ] : Inside addEmailAlertTemplate API.",1);
		if(Alerts.accessAlerts().isAlertEmailTemplateExists(EmailTemplateName)){
			System.out.println(EmailTemplateName +" is already exist.");
		} else {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb = elementparser.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
				if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("comboBtnSpan")){
					if(elem.getText().trim().equals("Add Email Template")){
						WebUtility.accessWebUtility().clickElement(elem);
						break;
						}
					}
				}
			ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb2 = elementparser2.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb2)){
				if(elem.getText().trim().equals("Task Email Template")){
					TLM.accessTLM().addReport(" [ API | addProfileEmailAlertTemplate ] : Clicked on Task Email Template Button sucessfully",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				}
			}
			ElementParser PopUpParser2 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement wb4 = PopUpParser2.getElementObj();
			List<WebElement> dataList = ElementParser.accessParser().getListOfElements("input", wb4);
			for(WebElement value : dataList){
				if(value.getAttribute("name").equals("templateName")){
					WebUtility.accessWebUtility().setElementText(value, EmailTemplateName);
					break;
					}
			}
			this.objBrowser.objTLM.addReport(" [ API | addEmailAlertTemplate ] : Going to Click on Ok button.",1);
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a",wb4 )){
				try{
					// TODO it required two clicks.
					if(elem.getText().equals("Create")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Create Button sucessfully",1,"EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
						}
					}catch(Exception e){}
				}
			}
		}
	
	
	public void addProfileEmailAlertTemplate(String EmailTemplateName){
		/***************************************************************************
		 * Function for addProfileEmailAlertTemplate
		 * ReportTemplateName : addProfileEmailAlertTemplate name which you want to add as new Email template
		 * Usage as :  Alerts.accessAlerts().addProfileEmailAlertTemplate("ABC");
		 ***************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | addProfileEmailAlertTemplate ] : Inside addProfileEmailAlertTemplate API.",1);
		if(Alerts.accessAlerts().isAlertEmailTemplateExists(EmailTemplateName)){
			System.out.println(EmailTemplateName +" is already exist.");
		} else {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
				if(elem.getText().equals("Add Email Template") && elem.isDisplayed()){
					elem.click();
					break;
				}
			}
			ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb2 = elementparser2.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb2)){
				if(elem.getText().trim().equals("Profile Email Template")){
					TLM.accessTLM().addReport(" [ API | addProfileEmailAlertTemplate ] : Clicked on Profile Email Template Button sucessfully",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				}
			}
			ElementParser PopUpParser2 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement wb4 = PopUpParser2.getElementObj();
			
			List<WebElement> dataList = ElementParser.accessParser().getListOfElements("input", wb4);
			for(WebElement value : dataList){
				if(value.getAttribute("name").equals("templateName")){
					WebUtility.accessWebUtility().setElementText(value, EmailTemplateName);
					break;
					}
			}
			this.objBrowser.objTLM.addReport(" [ API | addProfileEmailAlertTemplate ] : Going to Click on Ok button.",1);
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a",wb4 )){
				try{
					// TODO it required two clicks.
					if(elem.getText().equals("Create")){
						TLM.accessTLM().addReport(" [ API | addProfileEmailAlertTemplate ] : Clicked on Create Button sucessfully",1,"EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
						}
					}catch(Exception e){}
				}
			}
		}
		
	/*********************************
	 * Delete ReportTemplates
	 **********************************/
	/**
	 * @param array
	 */
	/**
	 * @param array
	 */
	public void deleteEmailAlertTemplates(List<String> array){
		/**************************************************************************
		 * Function for deleting Email alert template.
		 * ArrayList<String> array = new ArrayList<String>();
		 * array.add("abc");
		 * array.add("bcd");
		 * Usage as : Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		 ***************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | deleteEmailAlertTemplates ] : Inside deleteEmailAlertTemplates API.",1);
		this.gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for(String template : array){
			try{
				WebUtility.accessWebUtility().editFormElementForLabel(wb, template, "CheckBox", "ON","Backward");
				} catch(Exception e){
					System.out.println(template + " is not present.");
				}
		}
		/* Click on Delete Button. */
		try{
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Delete Button successfully... ", 
					1, "EQ",WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
			if(Browser.getBrowserInstance().isAPIStepMarkPresent(686)){
				return;
			}
			
			
			
			WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popup)){
				if(elem.getText().trim().equals("OK")){
					TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on OK Button successfully... ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem)== 1 ? 1 : 0, 1);
					break;
					}
				}			
			} catch( Exception e){
				System.out.println("Email Template not exist.");
				}
				
		}
	
	
	/*********************************
	 * Delete ALL ReportTemplates
	 **********************************/
	public void deleteAllEmailAlertTemplates(String option){
		/**************************************************************************
		 * Function for deleting Email alert template.
		 * ArrayList<String> array = new ArrayList<String>();
		 * array.add("abc");
		 * array.add("bcd");
		 * Usage as : Alerts.accessAlerts().deleteAllEmailAlertTemplates(array);
		 ***************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | deleteAllEmailAlertTemplates ] : Inside deleteAllEmailAlertTemplates API.",1);
		this.gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "#", "CheckBox", "ON","Backward");
		WebElement wb1 = elementparser.getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Delete Button successfully... ", 1, "EQ",WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
		/* Click on delete ok and Cancel  */
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		if(option.equalsIgnoreCase("Ok") ){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)){
				if(elem.getText().trim().equals("OK")){
					elem.click();
					break;
				}
			}
		}else if(option.equalsIgnoreCase("Cancel")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)){
				if(elem.getText().trim().equals("Cancel")){
					elem.click();
					break;
				}
			}
		}else{
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Wrong Argument is passed.", 1, "EQ",0, 1);
		}
		}
	
	
	
	/*************************
	 * Copy Email alert Template
	 ***************************/
	public void copyEmailAlertTemplate(String oldEmailAlertTemplate,String newEmailAlertTemplate,String Action){
		/**************************************************************************************
		 * Method for Copy an Email Alert Template
		 * Usage as :
		 * Alerts.accessAlerts().copyEmailAlertTemplate("Baton Default Report","abc","OK");
		 ****************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | copyEmailAlertTemplate ] : Inside CopyReportTemplate API.",1);
		this.gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		Table objTable=null;
		List<WebElement> tableElement = wb.findElements(By.tagName("table"));
		Table objTable1 = new Table(tableElement.get(0));
		int coumn = objTable1.getColIdxOfHeader("Name");
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
			objTable = new Table(tableElem);
			if(objTable.getCellInstance(0,coumn)!=null &&  
					objTable.getCellInstance(0,coumn).getText().trim().equals(oldEmailAlertTemplate)){
				WebUtility.accessWebUtility().editFormElementForLabel(tableElem,oldEmailAlertTemplate,"CheckBox","ON","Backward");
				break;
				}
			}
		Browser.getBrowserInstance().delay(3);
		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Copy");
		Browser.getBrowserInstance().delay(3);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Name","Edit",newEmailAlertTemplate,"Forward");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",webelementpop)){
			if(elem.getAttribute("value") != null && elem.getAttribute("value").equals(Action)){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
				}
			}
		}
	/*******************************************
	 * This Method Import Email Alert Template.
	 ******************************************/
	public void importEmailALertTemplate(String EmailAlerttemplateName ,Boolean override){
		/**************************************************************************
		 * Method for Import Email Alert Template.
		 * Usage as :  Alerts.accessAlerts().importEmailALertTemplate("abc",true);
		 **************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | importEmailALertTemplate ] : Inside importEmailALertTemplate API.",1);
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump"+  File.separator + "EmailAlertTemplate" + File.separator + EmailAlerttemplateName;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			FilePath = FilePath.replaceAll("/", "\\\\");
		System.out.println("Template name   : " + FilePath);
		
		}
		else{
			System.out.println("Code is running in Mac");
			FilePath = FilePath.replaceAll("\\\\", "/");
		}
		this.gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Import");
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){
			if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file")){
				Elem.sendKeys(FilePath);
				Browser.getBrowserInstance().delay(1);
				break;
				}
			}
		if(override.equals(true)){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Override","CheckBox","ON","Forward");	
			}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", webelementpop)){
			if(elem.getText().equals("Import")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Import Button sucessfully",1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				}
			}
		
		Browser.getBrowserInstance().delay(2);
		}
	
	/****************************************
	 * This API Restore Email ALert Templates
	*****************************************/
	public void restoreEmailAlertTemplates(List <String> multipleVals){
		/****************************************************************************
		 * <This API Restore Email ALerts.>
		 * Parameter : ArrayList<String> array = new ArrayList<String>();
		 *             array.add("abc");
		 *             array.add("bcd");
		 *             
		 * Usage as : Alerts.accessAlerts().restoreEmailAlertTemplates(array);
		 ***************************************************************************************/
		this.objBrowser.objTLM.addReport("[API | restoreEmailAlertTemplates] : API Restore Email ALert Templates.",1);
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		this.gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(2);
		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Restore");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(String alertTemplate : multipleVals){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, alertTemplate, "CheckBox", "ON","Forward");
		}
		
//		action.keyDown(Keys.CONTROL);
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("option",webelementpop)){
//			if(multipleVals.contains(elem.getText())){
//				elem.click();
//				Browser.getBrowserInstance().delay(1);
//			}
//		}
//		action.keyUp(Keys.CONTROL);
		
		
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "Restore");
		}
	
	/****************************************
	 * This API Export Email ALert Templates
	*****************************************/
	public void exportEmailAlertTemplates(String Template){
		/****************************************************************************
		 * <This API Export Email ALerts.>
		 * 
		 * Parameter : Template name  = Template
		 *             
		 * Usage as : Alerts.accessAlerts().exportEmailAlertTemplates(array);
		 ***************************************************************************************/
		this.objBrowser.objTLM.addReport("[API | exportEmailAlertTemplates] : API Export Email ALert Templates.",1);
		this.gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		Table objTable = null;
		List<WebElement> tableElement = wb.findElements(By.tagName("table"));
		Table objTable1 = new Table(tableElement.get(0));
		int coumn = objTable1.getColIdxOfHeader("Name");
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
			objTable = new Table(tableElem);
			if(objTable.getCellInstance(0,coumn) != null && 
					objTable.getCellInstance(0,coumn).getText().trim().equals(Template)){
				WebUtility.accessWebUtility().editFormElementForLabel(tableElem,Template,"CheckBox","ON","Backward");
				break;
				}
		}
		Browser.getBrowserInstance().delay(3);
		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Export");
	}
	
	
	/***********************************************************
	 * edit Email Alert Template.
	 ***********************************************************/
	public void editEmailAlertTemplate(String TemplateName ,HashMap <String, List<String>> data){
		/**********************************************************************************
		 * <This API Edit an Email alert template>
		 * 
		 * Parameter :  List<String> To = new ArrayList<String>(); 
		 * To.add("btnreg11@nda.interrasystems.com");
		 * List<String> IP = new ArrayList<String>(); 
		 *  IP.add("192.168.5.112");
		 * List<String> From = new ArrayList<String>(); 
		 * From.add("btnreg4@nda.interrasystems.com");
		 * List<String> Subject = new ArrayList<String>();
		 * Subject.add("event");
		 * Subject.add("mediaFileName");
		 * Subject.add("result");
		 * Subject.add("status");
		 * List<String> Attachments = new ArrayList<String>();
		 * Attachments.add("PDF");
		 * Attachments.add("XLS");
		 * Attachments.add("BVR");
		 * List<String> Description = new ArrayList<String>();
		 * Description.add("This is Description.");
		 * List<String> Template = new ArrayList<String>();
		 * Template.add("Container Errors Report");
		 * HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		 * data1.put("To", To);
		 * data1.put("From", From);
		 * data1.put("Subject", Subject);
		 * data1.put("Attachments", Attachments);
		 * data1.put("Description", Description);
		 * data1.put("Report Template", Template);
		 * data1.put("IP", IP);
         *
         * Usage : Alerts.accessAlerts().editEmailAlertTemplate("Detailed Alert E-mail",data1);
		 *****************************************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Alerts::editEmailAlertTemplate] : This API Edit the email alert Template.", 1);
		this.gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
		/** Click on email Alert Template*/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement elem :List1){
			System.out.println(elem.getText());
			if(elem.getText().equals(TemplateName)){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		/** Click on Edit Button*/
		Browser.getBrowserInstance().delay(5);
		ElementParser buttonparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement Button = buttonparser.getElementObj();
		//WebUtility.accessWebUtility().selectFormButton(Button, "Edit");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");
		/** Enter the data  */
		Browser.getBrowserInstance().delay(5);
		ElementParser edittparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement editData = edittparser.getElementObj();
		List<WebElement> dataList = ElementParser.accessParser().getListOfElements("input", editData);
		for(WebElement value : dataList){
			if(value.getAttribute("name").equals("fromId")){
				if(data.containsKey("From")){
					WebUtility.accessWebUtility().setElementText(value, data.get("From").get(0));
					}
				} 
			else if(value.getAttribute("name").equals("replyToId")){
				if(data.containsKey("To")){
					WebUtility.accessWebUtility().setElementText(value, data.get("To").get(0));
					}
				}
			else if(value.getAttribute("name").equals("mailSubject")){
				if(data.containsKey("Subject")){
					value.clear();
					for(String str : data.get("Subject")){
						switch(str){
						case "event" :
							value.sendKeys("${Alert.event} ");
							break;
						case "mediaFileName" : 
							value.sendKeys("${Task.mediaFileName} ");
							break;
						case "result" : 
							value.sendKeys("${Task.result} ");
							break;
						case "status" : 
							value.sendKeys("${Task.status} ");
							break;
						default : 
							value.sendKeys(str);
							break;
							}
						}
					}
				}
			else if(value.getAttribute("name").equals("natMap")){
				if(data.containsKey("IP")){
					WebUtility.accessWebUtility().setElementText(value, data.get("IP").get(0));
					}
				}
			else if(value.getAttribute("name").equals("attachPdf")){
				if(data.containsKey("Attachments")){
					if(data.get("Attachments").contains("PDF"))
						if(!value.isSelected())
							value.click();
					}
				}
			else if(value.getAttribute("name").equals("attachXls")){
				if(data.containsKey("Attachments")){
					if(data.get("Attachments").contains("XLS"))
						if(!value.isSelected())
							value.click();
					}
				}
			else if(value.getAttribute("name").equals("attachBvr")){
				if(data.containsKey("Attachments")){
					if(data.get("Attachments").contains("BVR"))
						if(!value.isSelected())
							value.click();
					}
				}
			}
		if(data.containsKey("Description")){
			for(WebElement value2 : ElementParser.accessParser().getListOfElements("textarea", editData)){
				try{
					if(value2.getAttribute("name").equals("description")){
						WebUtility.accessWebUtility().setElementText(value2,data.get("Description").get(0));
						break;
						}
					}catch(Exception e){}
				}
			}
		if(data.containsKey("Report Template")){
			for(WebElement value3 : ElementParser.accessParser().getListOfElements("option", editData)){
				try{
					if(value3.getText().equals(data.get("Report Template").get(0))){
						value3.click();
						break;
						}
					}catch(Exception e){}
				}
			}
		Browser.getBrowserInstance().delay(3);
		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		}
	
		
	/***********************************************************
	 * editAlert Alert.
	 ***********************************************************/
	public void editAlert(String Alert , HashMap<String,String> alertInfo) {
	  if(master.UI_REST=="UI")
	  {
		this.objBrowser.objTLM.addReport("ALB [Alerts::editAlert] : This API Edit the alert.", 1);
		
		this.gotoAlertsPage();
		/*Click on HOme drop down button*/
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
				break;
			}
		}
		/*Click on required alert. */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("a" , wb)){
			if(ele.getText().equals(Alert)){
				WebUtility.accessWebUtility().clickElement(ele);
				break;
			}
		}
		/*Click on Edit Button */
		Browser.getBrowserInstance().delay(3);
		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/*Edit Required setting */
		ElementParser editElement = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement editWB = editElement.getElementObj();
		if(alertInfo.containsKey("Test Plan")){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("td" , editWB)){
				if(	elem.getAttribute("class") !=null && elem.getAttribute("class").equals("dijitReset dijitStretch dijitButtonContents")){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
			ElementParser testplanpopup = ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION");
			WebElement test = testplanpopup.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("td" , test)){
				if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitReset dijitMenuItemLabel") 
						&& elem.getText().equals(alertInfo.get("Test Plan"))){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
		}
		if(alertInfo.containsKey("When")){
			for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL", editWB)){
				if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton")){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
			ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
			WebElement wb3 = PopUpMenu.getElementObj();
			for(String value : alertInfo.get("When").split(",")){
				for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wb3 )){
					Table objTable = new Table(tab);
					try{
						int row = objTable.getRowCount();
						int col = objTable.getColCountOfRow(row-1);
						for(int i =0; i<row;i++){
							for(WebElement elem1 : objTable.getElementObjListOfCell(i,1) ){
								if(elem1.getText().equalsIgnoreCase(value)){
									for(int j=0; j<col; j++){
										for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
											try{
												}catch(Exception e){}
											if(null != elem2.getAttribute("class")  && 
													elem2.getAttribute("class").equals("dijitReset dijitMenuItemIconCell")){
												WebUtility.accessWebUtility().clickElement(elem2);
												break;
												}
											}
										}
									}
								}
							}
						}catch(Exception e){}
				}
			}
			WebUtility.accessWebUtility().editFormElementForLabel(editWB, "Name", "NONE", "NONE", "Forward");
		}
		ElementParser editElement2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement editWB2 = editElement2.getElementObj();
		
		if(alertInfo.containsKey("Send an E-mail alert")){
			for(String value : alertInfo.get("Send an E-mail alert").split(",")){
				if(value.equalsIgnoreCase("ON")){
					for(WebElement check : ElementParser.accessParser().getListOfElements("input",editWB2 )){
						try{
							if(check.getAttribute("name").equals("emailAlert")){
								if(!check.isSelected()){
									WebUtility.accessWebUtility().clickElement(check);
									break;
								}
							}
						}catch(Exception e){}
					}
				}else if(value.equalsIgnoreCase("Select a group")){
					for(WebElement check : ElementParser.accessParser().getListOfElements("option",editWB2 )){
						try{
							if(check.getText().equals("Select a group")){
								WebUtility.accessWebUtility().clickElement(check);
								break;
							}
						}catch(Exception e){}
					}
					ElementParser selectgroup = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					WebElement group = selectgroup.getElementObj();
					for(WebElement check : ElementParser.accessParser().getListOfElements("option",group )){
						try{
							if(check.getText().equals(alertInfo.get("Send an E-mail alert").split(",")[2])){
								WebUtility.accessWebUtility().clickElement(check);
								break;
							}
						}catch(Exception e){}
					}
				}else if(value.equalsIgnoreCase("Enter an e-mail id")){
					for(WebElement check : ElementParser.accessParser().getListOfElements("option",editWB2 )){
						try{
							if(check.getText().equals("Enter an e-mail id")){
								if(check.isSelected()){
								}else{
									WebUtility.accessWebUtility().clickElement(check);
								}
								break;
							}
						}catch(Exception e){}
					}
					ElementParser EditEmail = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					WebElement Mail = EditEmail.getElementObj();
					WebUtility.accessWebUtility().editFormElementForLabel(Mail, "To *", "Edit", alertInfo.get("Send an E-mail alert").split(",")[2], "Forward");
				}
			}
		}if(alertInfo.containsKey("Using Template")){
			int flag = 0 ;
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span" , editWB)){
				if(flag == 1){
					if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("option") &&
							elem.getAttribute("class").trim().equals("dijitReset dijitInline dijitSelectLabel dijitValidationTextBoxLabel customDijitSelectLabel")){
						WebUtility.accessWebUtility().clickElement(elem);
						break ;
						}
					}else{
						System.out.println("::::::" + elem.getText());
						if(elem.getText().trim().contains("Using Template *")){
							flag = 1;
						}
					}
				}
			ElementParser testplanpopup = ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION");
			WebElement test = testplanpopup.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("td" , test)){
				if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitReset dijitMenuItemLabel") 
						&& elem.getText().equals(alertInfo.get("Using Template"))){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
		}
		ElementParser ListnerParse = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb4 = ListnerParse.getElementObj();
		if(alertInfo.containsKey("Send a TCP Message")){
			for(String value : alertInfo.get("Send a TCP Message").split(",")){
				if(value.equalsIgnoreCase("ON")){
					SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Send a TCP Message");
					//this.clickOnMessageCheckbox(wb4,"Send a TCP Message");
					}else if(value.equalsIgnoreCase("OFF")){
						System.out.println("Don't Click on check box.");
						SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Send a UDP Message");
						
						//this.clickOnMessageCheckboxOff(wb4,"Send a TCP Message");
						Browser.getBrowserInstance().delay(3);
						break;
					}else if(value.contains(".")){
						WebUtility.accessWebUtility().editFormElementForLabel(wb4, "Send a TCP Message", "Edit", value, "Forward");
					}else{
						//port
						WebUtility.accessWebUtility().editFormElementForLabel(wb4, "Send a UDP Message", "Edit", value, "Backward");
					}
			    }
		}
		if(alertInfo.containsKey("Send a UDP Message")){
			for(String value : alertInfo.get("Send a UDP Message").split(",")){
				if(value.equalsIgnoreCase("ON")){
					SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Send a UDP Message");
					
					//this.clickOnMessageCheckbox(wb4,"Send a UDP Message");
					}else if(value.equalsIgnoreCase("OFF")){
						System.out.println("Don't Click on check box.");
						SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Send a UDP Message");
						
						//this.clickOnMessageCheckboxOff(wb4,"Send a UDP Message");
						Browser.getBrowserInstance().delay(3);
						break;
					}else if(value.contains(".")){
						WebUtility.accessWebUtility().editFormElementForLabel(wb4, "Send a UDP Message", "Edit", value, "Forward");
					}else{
						//port
						WebUtility.accessWebUtility().editFormElementForLabel(wb4, "Send an HTTP Message", "Edit", value, "Backward");
						}
				}
		}
		if(alertInfo.containsKey("Send an HTTP Message")){
			for(String value : alertInfo.get("Send an HTTP Message").split(",")){
				if(value.equalsIgnoreCase("ON")){
					SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Send an HTTP Message");
					
					//this.clickOnMessageCheckbox(wb4,"Send an HTTP Message");
					}else if(value.equalsIgnoreCase("OFF")){
						System.out.println("Don't Click on check box.");
						SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Send an HTTP Message");
						
						//this.clickOnMessageCheckboxOff(wb4,"Send an HTTP Message");
						Browser.getBrowserInstance().delay(3);
						break;
					}else 
						WebUtility.accessWebUtility().editFormElementForLabel(wb4, "Send an HTTP Message", "Edit", value, "Forward");
			    }
		}
		if(alertInfo.containsKey("Send this alert for tasks scheduled by")){
			WebUtility.accessWebUtility().editFormElementForLabel(wb4, alertInfo.get("Send this alert for tasks scheduled by"), "RadioButton", "ON", "Backward");
		}
		/*Click on save button*/
		ElementParser ButtonParse = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement Button = ButtonParse.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",Button )){
			try{
				if(elem.getText().equalsIgnoreCase("save")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Create Button sucessfully",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
					}
				}catch(Exception e){}
			}
	  }
	  else if(master.UI_REST == "REST") {
		 RestApiCaller.accessRestApiCaller().editAlert(Alert, alertInfo) ;
	  }
		}
	
	/**
	 * TODO: For a time being for alert cases
	 */
	/*
	 * This Method is used to Click on Corresponding Radio Button of Test Plan
	 * Usage : Inside another method of class 
	 */
	
	
	public void clickonRadioButtonTestPlan(WebElement wbObj , String value){
		
		//Adding the code to change the pop up test plan count from 12 to 50 
		Browser.getBrowserInstance().delay(5);
//		for(WebElement element:ElementParser.accessParser().getListOfElements("option", wbObj)){
//			if(element.getText().equals("50")){
//				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : "
//						+ "Row per page 50 selected "+ " .. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		
		Browser.getBrowserInstance().delay(20);
		
		wbObj=SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		try{
			for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wbObj )){
				Table objTable = new Table(tab);
				try{
					for(WebElement ele : objTable.getElementObjListOfCell(0, 1) ){
						System.out.println("The Element in the "+ele.getText());
						if(ele.getText().equalsIgnoreCase(value)){
							try{
								int row = objTable.getRowCount();
								int col = objTable.getColCountOfRow(row-1);
								for(int i =0; i<row;i++){
									for(int j=0; j<col; j++){
										for(WebElement elem1 : objTable.getElementObjListOfCell(i,0) ){
											for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
												//Requires double click
												if(elem2.getTagName().equals("input") && elem2.getAttribute("type").equals("radio")){
													TLM.accessTLM().addReport(" [ Folders | Click on Radio Button ] : "
															+ "Clicking done on the "+ elem2.getAttribute("type") + " .. ", 1, "EQ",
															WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
													
													try
													{
													elem2.click() ;
													}
													catch(Exception ex) {
														
													}
													return;
													}
												}
											}
										}
									}
								}catch(Exception e){}
							}
						}
					}
				catch(Exception e){
					//                System.out.println("Inner Row error");
            }
        }
        TLM.accessTLM().addReport( " [ Folders |Test Plan]Test Plan Does not exist ......",1,"EQ",0, 1);
        return ;
        }
		catch(Exception e){
//            System.out.println("Exception occured while iterrating the loop ");
        }
    }
	
	
	/* Function for getElement From Alert Page */
	public void getElementFromAlertPage(String classname){
		String newxpath = "//tr/td[contains(@class,'"+classname+"')]";
		System.out.println(newxpath);
		String adminVisible;
		WebElement e1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(newxpath));
		if(e1.isDisplayed()){
			adminVisible = (Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(newxpath+"/div/span")).getText());
			System.out.println(adminVisible);
			if(adminVisible.equals("Administrator")) {
				 TLM.accessTLM().addReport( " [  Alert | Test Case ] :  ADMINISTRATOR SHOWING ......",1,"EQ",1, 1);
			       
			}
			else {
				TLM.accessTLM().addReport( " [  Alert | Test Case ] :  ADMINISTRATOR SHOWING ......",1,"EQ",0, 1);
			     
			}
		}
		else{
			TLM.accessTLM().addReport( " [  Alert | Test Case ] :  ADMINISTRATOR SHOWING ......",1,"EQ",0, 1);
	    
		}
	}
	
	public void clickonRadioButtonTestPlan(WebElement wbObj, String value,String version) {
		int flag=0;
		// Adding the code to change the pop up test plan count from 12 to 50
//		for (WebElement element : ElementParser.accessParser().getListOfElements("option", wbObj)) {
//			if (element.getText().equals("50")) {
//				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : Row per page 50 selected ", 1, "EQ", 
//						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
//				break;
//				}
//			}
		Browser.getBrowserInstance().delay(10);
		wbObj = SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wbObj)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						if (ele.getText().equalsIgnoreCase(value)) {
							try {
								int row = objTable.getRowCount();
								int col = objTable.getColCountOfRow(row - 1);
								for (int i = 0; i < row; i++) {
									for (int j = 0; j < col; j++) {
										for (WebElement elem2 : objTable.getElementObjListOfCell(i,j)) {
											boolean select = false;
											if (elem2.getTagName().equals("input") && elem2.getAttribute("type").equals("radio")) {
												TLM.accessTLM().addReport(" [ Folders | Click on Radio Button ] : Clicking done on the " + elem2.getAttribute("type"),1, "EQ",
														WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
												flag=1;
												select = elem2.isSelected();
												System.out.println("The value of select is   " + select);
												if (select == false) {
													TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Second Time for  label of Test Plan.",	1, "EQ",
															WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
													}
												}
											if(elem2.getTagName().equals("span") && elem2.getAttribute("role")!=null && elem2.getAttribute("role").equals("option")
													&& elem2.getText().equals("Select Version")){
												elem2.click();
												WebElement versionitem=ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
												for(WebElement e:ElementParser.accessParser().getListOfElements("td",versionitem)){
													System.out.println("The value entered in the value is    "+e.getText());
													if(e.getText().equals(version)){
														TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on the version of the Test Plan.",	1, "EQ", 
																WebUtility.accessWebUtility().clickElement( e ) == 1 ? 1 : 0, 1);
														return;
														}
													}
												}
											}
										}
									}
								} catch (Exception e) { }
							}
						}
					} catch (Exception e) { }
				}
			if(flag==0){
				TLM.accessTLM().addReport( " [ Folders |Test Plan]Test Plan Does not exist. ", 1, "EQ", 0, 1);
				return;
				}
			} catch (Exception e) { }
		}
	

	public String getUidOfGivenEmailEntry(String e_type, String name) {
	    TLM.accessTLM().addReport("[ Alert EMAIL ADDRESS Book REST ] Calling getUidOfGivenEmailEntry API....", 1);

	    try {
	        JSONArray allEntries = RestApiCaller.accessRestApiCaller().getEmailAddressBook();
	        for (int i = 0; i < allEntries.length(); i++) {
	            JSONObject entry = allEntries.getJSONObject(i);

	            String entryType = entry.optString("e_type", "");
	            String entryName = entry.optString("name", "");
	            if (entryType.equalsIgnoreCase(e_type) && entryName.equalsIgnoreCase(name)) {
	                String uid = entry.optString("uid", "");
	                TLM.accessTLM().addReport("[TEST] Found " + e_type + " UID for name '" + name + "': " + uid, 1);
	                return uid;
	            }
	        }
	        TLM.accessTLM().addReport("[TEST] No matching entry found for e_type: " + e_type + ", name: " + name, 0);
	        return null;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("Exception in getUidOfGivenEmailEntry: " + e.getMessage(), 3);
	        e.printStackTrace();
	        return null;
	    }
	}
	
	public void removeAllRowsFromAlertsBackUpTable() {
		String query = "DELETE FROM alerts_alertsbackup";
		try {
			Object rowsaffected = PostgresUtil.accessPostgresUtil().runQuery(query);
			this.objBrowser.objTLM
			.addReport(" [SmartFolder] : Rows Have been successfully deleted. Number of Rows deleted are >>" + rowsaffected.toString()  , 1,"EQ",1,1);
		} catch (Exception e1) {
			this.objBrowser.objTLM
			.addReport(" [SmartFolder] : Exception Occurred while deleting all rows"  , 1,"EQ",0,1);
		}
		
	}
	public boolean importContact(String filePath, String delimiterLabel, List<String> mailingLists) {

	    try {
	        // Open Import popup
	        Navigator.navigateTo("E-mail Address Book");
	        SuiteUtility.accessSuiteUtility().waitForPageLoading();
	        WebUtility.accessWebUtility().selectFormButton(null, "Import Contacts");
	        Browser.getBrowserInstance().delay(1);

	        /***********************
	         * Upload CSV File
	         ***********************/
	        WebElement uploadInput = Browser.getBrowserInstance().getDriverInstance()
	                .findElement(By.xpath("//input[@type='file' and @name='contactsFile']"));

	        uploadInput.sendKeys(filePath);

	        TLM.accessTLM().addReport("[IMPORT] Uploaded File: " + filePath, 1, "EQ", 1, 1);

	        Browser.getBrowserInstance().delay(1);

	        /***********************
	         * Select Delimiter
	         ***********************/
	        WebElement delimiterArrow = Browser.getBrowserInstance().getDriverInstance()
	                .findElement(By.xpath("//span[@class='testplanEditorSelect']"));

	        WebUtility.accessWebUtility().clickElement(delimiterArrow);
	        Browser.getBrowserInstance().delay(1);

	        /***********************
	         * Select Delimiter (CORRECT)
	         ***********************/
	        WebElement delimiterSelect = Browser.getBrowserInstance()
	                .getDriverInstance()
	                .findElement(By.xpath("//span[@class='testplanEditorSelect']/select"));

	        Select select = new Select(delimiterSelect);
	        select.selectByVisibleText(delimiterLabel);

	        TLM.accessTLM().addReport(
	            "[IMPORT] Selected delimiter: " + delimiterLabel,
	            1, "EQ", 1, 1
	        );

	        Browser.getBrowserInstance().delay(1);


	        /***********************
	         * Select Mailing Lists (checkbox)
	         ***********************/
	        if (mailingLists != null) {
	            for (String mlName : mailingLists) {

	                WebElement checkbox = Browser.getBrowserInstance().getDriverInstance()
	                        .findElement(By.xpath("//label[normalize-space()='" + mlName + "']/preceding-sibling::input"));

	                WebUtility.accessWebUtility().clickElement(checkbox);

	                TLM.accessTLM().addReport("[IMPORT] Selected Mailing List: " + mlName, 1, "EQ", 1, 1);
	            }
	        }

	        /***********************
	         * Click Import
	         ***********************/
	        SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Import");
	        Browser.getBrowserInstance().delay(2);

	        TLM.accessTLM().addReport("[IMPORT] Import Completed Successfully", 1, "EQ", 1, 1);

	        return true;

	    } catch (Exception e) {

	        TLM.accessTLM().addReport("[IMPORT] Exception: " + e.getMessage(), 0, "EQ", 0, 1);
	        e.printStackTrace();
	        return false;
	    }
	}
            
	
	
	

}
