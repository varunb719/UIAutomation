package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class Others {

	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static Others accessOthers = null;

	// Class constructor declared here
	private Others() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static Others accessOthers() {
		if (accessOthers == null) {
			synchronized (Others.class) {
				if (accessOthers == null) {
					accessOthers = new Others();
				}
			}
		}
		return accessOthers;
	}

	// Go to Others Setting

	public void gotoOthers() {
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Others")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ elem.getText().trim() + " .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
	}

	/*
	 * This method is used for Editing the Task cleanUp
	 */

	public void taskCleanUp(LinkedHashMap<String, String> map) {

		/*
		 * Parameters: Map is passed containing all the Setting name need to be
		 * changed as key and the value to be set as a value in map Way to give
		 * of map: TreeMap<String ,String> map= new TreeMap<String ,String>();
		 * map.put("Cleanup tasks older than (number of days)","200");
		 * map.put("Soft Cleanup Limit","500"); Returns:Nothing
		 * 
		 * Usage: Schedule_Jobs(map)
		 */

		this.gotoOthers();
		// Now going to Task Clean Up setting
		this.selectoptionfromOthersDropDown("Setup/Others/TaskCleanupPolicy");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
//		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement edit = CommonUtility.getElement("EDIT_BUTTON");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(edit);
		Browser.getBrowserInstance().delay(5);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"CENTER_FORM");
		wb = elementparser.getElementObj();
//		WebUtility.accessWebUtility().editFormElementForLabel(wb,
//				"Different Archive Policy Settings for Failed Tasks",
//				"CheckBox", "ON", "Forward");
		String LabelName = null;
		elementparser = ElementParser.accessParser().processElementAsForm(
				"CENTER_FORM");
		wb = elementparser.getElementObj();
		for (String s : map.keySet()) {
//			if (s.equals("Max Tasks")
//					|| s.equals("Tasks to retain")) {
			if (s.equals("Start removing tasks when task count is more than (Hard cleanup limit)")
					|| s.equals("Number of tasks to retain (Soft cleanup limit)*")) {
				LabelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(wb,
						LabelName, "Edit", map.get(LabelName), "Forward");
			}
			if (s.equals("Remove tasks older than (number of days)")
					|| s.equals("Number of warning tasks to retain")
					|| s.equals("Number of failed tasks to retain")
					|| s.equals("Retain failed and warning tasks upto (number of days)")) {
				LabelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(wb,
						LabelName, "CheckBox", "ON", "Forward");
				elementparser = ElementParser.accessParser()
						.processElementAsForm("CENTER_FORM");
				wb = elementparser.getElementObj();
				WebUtility.accessWebUtility().editFormElementForLabel(wb,
						LabelName, "Edit", map.get(LabelName), "Forward");
			}
			if (s.equals("Cleanup interval")) {
				LabelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(wb,
						LabelName, "Combo", map.get(LabelName), "Forward");
			}
			if (s.equals("Different Archive Policy Settings for Failed Tasks")) {
				LabelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(wb,
						LabelName, "CheckBox", map.get(LabelName), "Forward");
			}
			if (s.equals("Task Retention Policy")) {
				LabelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(wb,
						LabelName, "CheckBox", map.get(LabelName), "Forward");
			}
		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");

	}

	/*
	 * This Method is used to Edit the Setting of Baton which are Present Under Setup -> Others-> Baton System Settings 
	 */
	public void editbatonSystemSettings(TreeMap<String,TreeMap<String,ArrayList<String>>> Map){
		
		/*
		 * Parameters: Map is passed containing all the Setting heading name need to be
		 * changed as key and inner map contains a String as Key and Value in the List 
		 * Inner map key is the Setting name under the Main Heading name which is need to be changed 
		 * list contains 2 parameters i.e User has to pass two Parameters in the List as at index 0 The HTML object Type of the Edit value and 
		 * at list index of 1 should contain the value.
		 * If the Parameter to be edited gets enabled on clicking of "Checkbox" then user need to pass "3" parameters in the list
		 * i.e. at index "0" a checkbox at index "1" a HTMLOBJ of Edit Type and at index "2" The value to be inserted for that Edit Box 
		 * 
		 * 
		 * Usage:
		 * ArrayList<String> list = new ArrayList<String>();
		 * list.add("CheckBox");
		 * list.add("ON");
		 * ArrayList<String> list1 = new ArrayList<String>();
		 * list1.add("Checkbox");
		 * list1.add("Edit");
		 * list1.add("15000");
		 * TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		 * TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		 * TreeMap<String, ArrayList<String>> innermap1=new TreeMap<String, ArrayList<String>>();
		 * innermap.put("Always Re-Attempt Aborted Tasks", list);
		 * innermap.put("Restrict number of maximum files for scheduling",list1);
		 * 
		 * map.put("Session Policy", innermap);
		 * map.put("FTP Server Settings", innermap1);
		 * 
		 * 
		 * 
		 * 		 */
		
		this.objBrowser.objTLM
		.addReport("ALB [Others::editbatonSystemSettings] : This API is used for edit Baton Systems Settings  in Accounts Section.....", 1);
//		this.gotoOthers();
		// Now going to Baton Systems Setting
//		this.selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		Navigator.navigateTo("Baton System Settings");
		
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		elementparser = ElementParser.accessParser().processElementAsForm(
				"CENTER_FORM");
		wb = elementparser.getElementObj();
		for (String editValue : Map.keySet()){
			/*
			 * This 1 key is used for System name and External Domain Name
			 */
			if(editValue.equals("1")){
				
				for (String s : Map.get(editValue).keySet()) {
					List<WebElement> List = new ArrayList<WebElement>();
					List = ElementParser.accessParser().getListOfElements(
							"ALL",
							ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM")
									.getElementObj());
					if (s.equals("System Name")) {
						for (WebElement e : List) {
							if (null != e
									.getAttribute("name")
									&& e.getAttribute("name")
											.equals("systemName")) {
								e.clear();
								e.sendKeys(Map.get(editValue).get(s).get(1));
								e.click();
								break;
							}
						}
					}
					if (s.equals("External Domain Name")) {
						for (WebElement e : List) {
							if (null != e
									.getAttribute("name")
									&& e.getAttribute("name")
											.equals("domainName")) {
								e.clear();
								e.sendKeys(Map.get(editValue).get(s).get(1));
								break;
							}
						}
					}
				}
				
			}
			if(editValue.equals("Session Policy")){

				
				for (String s : Map.get(editValue).keySet()) {
					System.out.println(s);
					if (s.equals("Time-Out (seconds)")) {
						WebUtility.accessWebUtility()
								.editFormElementForLabel(wb, editValue, Map.get(editValue).get(s).get(0),Map.get(editValue).get(s).get(1),
										"Forward");
			
					}
					if (s.equals("Resolution (seconds)")) {
						WebUtility.accessWebUtility()
								.editFormElementForLabel(wb, s, Map.get(editValue).get(s).get(0),Map.get(editValue).get(s).get(1),
										"Forward");
					}
				}
			}
			if(!editValue.equals("1") && !editValue.equals("Session Policy")){
			for(String innerValue:Map.get(editValue).keySet()){
				//TODO: Need to have Discussion of the Functionality Will Work Fine but Need to Wait till Fix
				if(Map.get(editValue).get(innerValue).size()==3){
					WebUtility.accessWebUtility().editFormElementForLabel(wb,innerValue, "CheckBox","ON","Forward");
					Browser.getBrowserInstance().delay(2);
					elementparser = ElementParser.accessParser().processElementAsForm(
							"CENTER_FORM");
					wb = elementparser.getElementObj();
					WebUtility.accessWebUtility().editFormElementForLabel(wb,innerValue,Map.get(editValue).get(innerValue).get(1),Map.get(editValue).get(innerValue).get(2),"Forward");
				}
				else{
					WebUtility.accessWebUtility().editFormElementForLabel(wb,innerValue,Map.get(editValue).get(innerValue).get(0),Map.get(editValue).get(innerValue).get(1),"Forward");
				}
			}
			//inner Key//
			}
			//outerKey//
				}
		if(this.objBrowser.isAPIStepMarkPresent(1)) {
            return;
        } 
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
	}
	
	
	
	/*
	 * This Method is used to select the value from dropdown of Others
	 * Inside other method This method has to be called and passing a parameter in it menu items
	 */
	public void selectoptionfromOthersDropDown(String menuitem){
		
		
		Browser.getBrowserInstance().delay(5);
		outer:for (WebElement elem : ElementParser.accessParser().getListOfElements("a",ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Others")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				Browser.getBrowserInstance().delay(3);
				ElementParser elementparser = ElementParser.accessParser()
						.processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser()
						.getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem")
							&& element.getAttribute("menuitem").equals(
									menuitem)) {
						TLM.accessTLM().addReport(
								" [ REPORT | BatonSystemSettings ] : Clicking done on the "
										+ element.getAttribute("menuitem")
												.trim() + " .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility().clickElement(
										element) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		
	Browser.getBrowserInstance().delay(2);	
	}
	
	public void initiateCleanUp(String cleanup){
		
		this.gotoOthers();
		Browser.getBrowserInstance().delay(5);
		this.selectoptionfromOthersDropDown("Setup/Others/TaskCleanupPolicy");
		
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		for(WebElement elm : ElementParser.accessParser().getListOfElements("span", form)){
			if( null != elm.getAttribute("id") && elm.getAttribute("id").contains("arrowBtnDom")){
//				elm.click();
				WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(elm);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		//To click on the task clean up.
		for(WebElement elm : ElementParser.accessParser().getListOfElements("a", form)){
			if(elm.getText().contains(cleanup)){
				elm.click();
				break;
			}
		}		
	}
}
