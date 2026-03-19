
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0032 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can not create program configuration for same number of channels more than once...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0032,TP_J_0031");
		attributeMap.put("SVN_REVISION","71036");	
	}
	public TP_J_0032(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0032 ..... ",1); 	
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
				if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().equals("Audio Program Configuration")){
					List<WebElement> list = new ArrayList<WebElement>();				
					list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
					flag=0;
					int first_check=0;	
//					for (WebElement e1 : list) {
//						// Click on + button
//						try{
//							if(e1.getText().equals("Remove configuration")){
//								 TLM.accessTLM().addReport(" [ REPORT | TP_J_0510] :Clicking on Remove configuration icon for  Define track layout for",
//											1, "EQ",WebUtility.accessWebUtility().clickElement(e1)==1?1:0, 1);
//								 break;
//								 
//								 }	
//						}catch(Exception e3){}
//						}
//						Browser.getBrowserInstance().delay(5);
//						list.clear();
						list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
						for (WebElement e : list) {																
							if(e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){
								TLM.accessTLM().addReport(" [ REPORT | TP_J_0032] :Clicking on dropdown button  for Define track layout for",
										1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
								break;
						}}
						// step 2 :Click on drop down menu for �Define track layout :� for Audio Program Configuration
						ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
						List<WebElement> list1 = new ArrayList<WebElement>();						
						list1=ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());	
						// Merging 513
						this.Testcases513(list1);
						for(WebElement  elem1 : list1){							
							// step 3 :Select "8" from drop down menu and click on �+� button.
							if(elem1.getText().trim().equals("8")){											
									TLM.accessTLM().addReport(" [ REPORT | TP_J_0032] :Clicking on Define track layout for  "+elem1.getText(),
											1, "EQ",WebUtility.accessWebUtility().clickElement(elem1)==1?1:0, 1);	
									flag+=1;
									break;
		                    	}
						}					
						for (WebElement e : list) {
								// Click on + button
								try{
									if(e.getAttribute("role")!=null){								
									}
									if(e.getAttribute("role")!=null && e.getAttribute("role").equals("presentation")){
										 TLM.accessTLM().addReport(" [ REPORT | TP_J_0032] :Clicking on + icon for  Define track layout for",
													1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);		
										break;
									}}
							catch(Exception e2) {}
							}	
						flag=0;
						list = ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(row,1));
						for (WebElement e : list) {	
							if(flag==1 && e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){								
								TLM.accessTLM().addReport(" [ REPORT | TP_J_0032] :Clicking on dropdown button  for Define track layout for",
										1, "EQ",WebUtility.accessWebUtility().clickElement(e)==1?1:0, 1);
								break;
						}
							if(e.getAttribute("role")!=null && e.getAttribute("role").equals("option")){
								flag=1;
							}
						}
						// step 2 :Click on drop down menu for �Define track layout :� for Audio Program Configuration
						 DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
						 list1 = new ArrayList<WebElement>();	
						 list1=ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());						
						for(WebElement  elem1 : list1){					
							if(elem1.getText().trim().equals("8")){		
									flag=0;
									TLM.accessTLM().addReport(" [ REPORT | TP_J_0032] : user can not create program configuration for same number of channels more than once"+elem1.getText(),
											1, "EQ",0, 1);
									return;
							}						
						}	
				}
			}
					
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0032] :user can not create program configuration for same number of channels more than once",
								1, "EQ",flag==1?1:0, 1);									
				
}
	private void Testcases513(List<WebElement> list1) {		
		String[] DefineAudioProg = new String[]{"2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","22","24","26","32","48","64"};
		List<String> list2 = new ArrayList<String>();	
		String Xpath = "//span[text()='Audio Channel Assignment']";
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", el);
		Browser.getBrowserInstance().delay(5);
		for(WebElement  elem1 : list1){								
			if(elem1.getText() == null || elem1.getText().equals("")){
				
			}else{
				if(!list2.contains(elem1.getText().trim()) && elem1.getText().length()<=2){
					list2.add(elem1.getText().trim());
					}
			}
			}						
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0495] :Verified the different track layout options available in drop down.",
				1, "EQ",list2.equals(Arrays.asList(DefineAudioProg))==true ?1:0, 1);	
	
}

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0032 ..... ",1); 
		
		 
     }
}