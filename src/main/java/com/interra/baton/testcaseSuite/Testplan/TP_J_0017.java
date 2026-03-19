package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0017 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the values shown in drop down menu Define new logical program with for Audio Program Configuration present in Global Settings...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0017");
		attributeMap.put("SVN_REVISION","71036");	
	}
	public TP_J_0017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		 List<String> list_1 = Arrays.asList("1","2","3","4","6","8");	
		 List<String> list2 = new ArrayList<String>();	
		this.objBrowser.objTLM.addReport("ALB [Verification settings] : Clicking on verification settings", 1);
		//Step 1 :Go to Planner->Test Plans->Global Settings->Verification Settings->Audio Settings.
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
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
								TLM.accessTLM().addReport(" [ REPORT | TP_J_0493] :Clicking on dropdown button  for Define track layout for",
										1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
								break;
					}}
					// step 2 :Click on drop down menu for �Define track layout :� for Audio Program Configuration
						ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
						List<WebElement> list1 = new ArrayList<WebElement>();						
						list1=ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());										
						for(WebElement  elem1 : list1){
							// step 3 :Select "8" from drop down menu and click on �+� button.
							if(elem1.getText().trim().equals("16")){								
									TLM.accessTLM().addReport(" [ REPORT | TP_J_0493] :Clicking on Define track layout for  "+elem1.getText(),
											1, "EQ",WebUtility.accessWebUtility().clickElement(elem1)==1?1:0, 1);									                       	                        	
				         	}
						}			
						for (WebElement e : list) {
							// Click on + button
							try{							
								if(e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation")){
									 TLM.accessTLM().addReport(" [ REPORT | TP_J_0493] :Clicking on + icon for  Define track layout for",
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
									TLM.accessTLM().addReport(" [ REPORT | TP_J_0493] :Clicking on drop down icon for  Define new logical track",
											1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
									break;
						}}
						ElementParser DropDown1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
						List<WebElement> list4 = new ArrayList<WebElement>();	
						list4=ElementParser.accessParser().getListOfElements("ALL", DropDown1.getElementObj());
						for(WebElement  elem1 : list4){		
						//Step 4 : Select "4" in "Define new logical track with: ".
							if(elem1.getText() == null || elem1.getText().equals("")){
									
								}else{
									if(!list2.contains(elem1.getText().trim()) && elem1.getText().length()<=2){
										list2.add(elem1.getText());
									}         
				                	                        	
				            }
						}						
						
					}
				}
			 TLM.accessTLM().addReport(" [ REPORT | TP_J_0493] :values shown in drop down menu Define new logical program with for Audio Program Configuration present in Global Settings",
						1, "EQ",list2.equals(list_1)==true?1:0, 1);	
			
	}
 		
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0017 ..... ",1); 

		 
     }
}