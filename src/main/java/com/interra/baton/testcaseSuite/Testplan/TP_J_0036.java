
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0036 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can define multiple channel configuration using '+'...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0036,TP_J_0037");
		attributeMap.put("SVN_REVISION","71036");	
	}
	public TP_J_0036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0036 ..... ",1); 
		List<WebElement> list1 = new ArrayList<WebElement>();	
		//Step 1 :Go to Planner->Test Plans->Global Settings->Verification Settings->Audio Settings.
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
				if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().equals("Audio Channel Assignment")){
					List<WebElement> list = new ArrayList<WebElement>();									
					list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));		
					 this.Change_layout("2",list,list1);
					 list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));		
					 this.Change_layout("4",list,list1);																																										
					 for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb)){							 
							if(Elem.getText().equals("Save")){
								TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :Click on save button ",
										1, "EQ",WebUtility.accessWebUtility().clickElement(Elem)==1?1:0, 1);	
								break;
							    }}
					    int BeforeAfter=1;
						list1 = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));		
						this.Checking_layout(BeforeAfter,list1);
						//TP_J_0037												
						list1 = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
						this.delete_layout(list1);	
						for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb)){							 
							if(Elem.getText().equals("Save")){
								TLM.accessTLM().addReport(" [ REPORT | TP_J_0511] :Click on save button ",
										1, "EQ",WebUtility.accessWebUtility().clickElement(Elem)==1?1:0, 1);	
								break;
							}}
						BeforeAfter=0;
						list1 = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
						this.Checking_layout(BeforeAfter,list1);
														
				}}				
}

	
private void Change_layout(String layout ,List<WebElement> list,List<WebElement> list1){
				
	for (WebElement e : list) {																
		if(e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :Clicking on dropdown button  for Define track layout for",
					1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
			break;
	}}
		// step 2 :Click on drop down menu for �Define track layout :� for Audio Channel Assignment
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");															
		list1=ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());	
		int flag=0;
		for(WebElement  elem1 : list1){		
				// step 3 :Select "2" from drop down menu and click on �+� button.
				if(elem1.getText().trim().equals(layout)){							
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :Clicking on Define track layout for  "+elem1.getText(),
								1, "EQ",WebUtility.accessWebUtility().clickElement(elem1)==1?1:0, 1);
						break;
				}}
				if (layout.equals("2")){
									for (WebElement e : list) {
						// Click on + button
						try{
							if(e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation")){
								flag+=1;
								 TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :Clicking on + icon for  Define track layout for",
											1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);		
								break;
							}									
							}catch(Exception e2) {}
					}
				}	
				else if (layout.equals("4")){
					for (WebElement e : list) {
						// Click on + button
						try{
							if(flag==3 && e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation")){
								 TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :Clicking on + icon for  Define track layout for",
											1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);		
								break;
							}
							if(e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation")){
								flag+=1;
							}																		
							}catch(Exception e2) {}
					}
				}		
        																																
			
	}


private void delete_layout(List<WebElement>list1) {
	int flag_click=0;
	String msgDeleteALLTemplate=null;
	int flag1=0;
	for(int i =0;i<2;i++)
		{
		for (WebElement e : list1) {
			// Click on - button
			try{
				if(flag_click==2){
					 break;
				 }
				else if(e.isDisplayed() &&e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation")){
					 TLM.accessTLM().addReport(" [ REPORT | TP_J_0510] :Clicking on - icon for  Define track layout for",
								1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
					 flag_click+=1;
					 }									
				}
		catch(Exception e2) {}
		}						
	}
	
}

private void Checking_layout(int BeforeAfter,List<WebElement>list1){
	int flag1=0;
	for (WebElement e : list1) {			
		if(e.getText().equals("Layout for 2 channels:")){		
				flag1+=1;
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :Layout for 2 channels: is present...........",1, "EQ",BeforeAfter, 1);
				}
						
		else if (e.getText().equals("Layout for 4 channels:")){
			flag1+=1;
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :Layout for 4  channels: is present",1, "EQ",BeforeAfter, 1);
			}}
	if(BeforeAfter==1){
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :user can define multiple channel configuration using '+'",
				1, "EQ",flag1==2?1:0, 1);		
	}
	else{
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0036] :user can define multiple channel configuration using '+'",
				1, "EQ",flag1==2?0:1, 1);	
	}
}

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0036 ..... ",1); 
 
     }
}