package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Look and feel of the Quality Issues  sub heading >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y010,POS_GUI_Y015");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_Y010 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_Y010.",1);
		// Goto Search Page
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "+ elem.getText().trim() + " .. ",	1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(3);
		// Click on hide save searches.
		ElementParser elementparser4 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb4 = elementparser4.getElementObj();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("ALL", wb4);
		for(WebElement e:l){
			if(null!=e.getAttribute("title") && e.getAttribute("title").equals("Hide Saved Searches")){
				e.click();
				break;
				}
			}
		/**Click on Home drop down button*/
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		
		ArrayList<String> VideoImagelist = new ArrayList<String>();
		ArrayList<String> NewVideoImagelist = new ArrayList<String>();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Video/Image", "ToggleArrowButton", "", "Forward");
		Browser.getBrowserInstance().delay(2);
		
		// Select check box
		int flag4 = 0 ;
		ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("SEARCHTASK");
		WebElement wb3 = PopUpMenu.getElementObj();
		for(WebElement e : ElementParser.accessParser().getListOfElements("td", wb3)){
			if(e.getText() != null || e.getText() != ""){
				VideoImagelist.add(e.getText());
			}
			
			try{
				if(flag4 == 3){
					if (e.getAttribute("type").equals("checkbox")){
						flag4 = 1;
						e.click();
						}
					}else if (e.getText().equals("Combing Artifact"))
						flag4 = 3 ;
				}catch(Exception e1){}
			}
		for(int i=0; i<VideoImagelist.size();i++ ){
			System.out.println(VideoImagelist.get(i));
			if(!VideoImagelist.get(i).equals("")){
				NewVideoImagelist.add(VideoImagelist.get(i));
			}
		}
		System.out.println(NewVideoImagelist);
		// Validate selected list
		int flag = 0 ;
		ElementParser elementparser8 = ElementParser.accessParser().processElementAsForm("SEARCHFORM");   // SEARCHFORM    CENTER_FORM
		WebElement wb8 = elementparser8.getElementObj();
		for(WebElement e : ElementParser.accessParser().getListOfElements("ALL", wb8)){
			try{
				if(flag == 3){
					if (e.getText().trim().equals("1 item(s) selected")){
						flag = 1;
						System.out.println("Pass");
						break;
						}
					}else if (e.getText().equals("Video/Image:"))
						flag = 3 ;
				}catch(Exception e1){}
			}
		// Click on reset button
//		WebUtility.accessWebUtility().selectFormButton(null, "Reset");
		WebElement reset = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Reset");
		WebUtility.accessWebUtility().clickElement(reset);
		// Validation selected list
		int flag2 = 0 ;
		ElementParser elementparser9 = ElementParser.accessParser().processElementAsForm("SEARCHFORM");   // SEARCHFORM    CENTER_FORM
		WebElement wb9 = elementparser9.getElementObj();
		for(WebElement e : ElementParser.accessParser().getListOfElements("ALL", wb9)){
			try{
				if(flag2 == 3){
					if (e.getText().trim().equals("1 item(s) selected")){
						flag2 = 1;
						System.out.println("Pass");
						break;
						}
					}else if (e.getText().equals("Video/Image:"))
						flag2 = 3 ;
				}catch(Exception e1){}
			}
			
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_Y010.",1);

	}

}
