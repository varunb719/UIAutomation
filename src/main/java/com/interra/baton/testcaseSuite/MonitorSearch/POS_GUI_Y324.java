package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y324 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify if searching of a testplan takes place from the entire list and not from the current list in all browsers .after navigating to tAsks�Search>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y324");
		attributeMap.put("SVN_REVISION","69845");	
	}
	
	public POS_GUI_Y324 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y324.",1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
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
		Browser.getBrowserInstance().delay(5);
		
		//To hide the Search Page left side 
		ElementParser elementparser4 = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb4 = elementparser4.getElementObj();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("ALL", wb4);
		for(WebElement e:l){
			
			if(null!=e.getAttribute("title") && e.getAttribute("title").equals("Hide Saved Searches")){
				e.click();
				break;
			}
		}
		
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		
			 
		for(WebElement e: ElementParser.accessParser().getListOfElements("img", wb)){
			if(null!=e.getAttribute("src") && e.getAttribute("src").contains("/resource/image/base/planner/testplan_generic_normal.svg")){
				WebUtility.accessWebUtility().clickElement(e);
			      break;
			}
		}
		
		WebElement	webelementpop = SuiteUtility.accessSuiteUtility()
				.getBatonPopup();
						
		for(WebElement e: ElementParser.accessParser().getListOfElements("input", webelementpop)){
			if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").contains("searchTP")){

                 e.clear();
                 e.click();
                 e.sendKeys("Ge");
			      break;
			}
		}			
		
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility()
				.getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", webelementpop)){
			if(element.getText().equals("50")){
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : "
						+ "Row per page 50 selected "+ " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		List<String> testPlanName= new ArrayList<String>();
		webelementpop =SuiteUtility.accessSuiteUtility().getBatonPopup();
		try{
			for(WebElement tab : ElementParser.accessParser().getListOfElements("table",webelementpop )){
				Table objTable = new Table(tab);
				try{
					for(WebElement ele : objTable.getElementObjListOfCell(0, 1) ){
						System.out.println("The Element in the "+ele.getText());
						testPlanName.add(ele.getText());
					}
				}
			catch(Exception e){
				//                System.out.println("Inner Row error");
        }
			}
			}
			catch(Exception e){}
		int flag=0;	
		if(testPlanName.size()==7 && testPlanName.contains("General eXchange Format (GXF) Test Plan")&& testPlanName.contains("Image Test Plan")
					&& testPlanName.contains("Material eXchange Format (MXF) Test Plan")
					){
				flag=1;
			}
				
			
			
			//For G only 
			webelementpop = SuiteUtility.accessSuiteUtility()
					.getBatonPopup();
							
			for(WebElement e: ElementParser.accessParser().getListOfElements("input", webelementpop)){
				if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").contains("searchTP")){

	                 e.clear();
	                 e.click();
	                 e.sendKeys("G");
				      break;
				}
			}			
			
			Browser.getBrowserInstance().delay(5);
			webelementpop = SuiteUtility.accessSuiteUtility()
					.getBatonPopup();
			for(WebElement element:ElementParser.accessParser().getListOfElements("option", webelementpop)){
				if(element.getText().equals("50")){
					TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : "
							+ "Row per page 50 selected "+ " .. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(20);
			 testPlanName= new ArrayList<String>();
			webelementpop =SuiteUtility.accessSuiteUtility().getBatonPopup();
			try{
				for(WebElement tab : ElementParser.accessParser().getListOfElements("table",webelementpop )){
					Table objTable = new Table(tab);
					try{
						for(WebElement ele : objTable.getElementObjListOfCell(0, 1) ){
							System.out.println("The Element in the "+ele.getText());
							testPlanName.add(ele.getText());
						}
					}
				catch(Exception e){
					//                System.out.println("Inner Row error");
	        }
				}
				}
				catch(Exception e){}
				if(testPlanName.size()==17 && testPlanName.contains("Enable All Logs GlobalTestPlan")&& testPlanName.contains("General eXchange Format (GXF) Test Plan")
						&& testPlanName.contains("GlobalTestPlan") && testPlanName.contains("Image Test Plan")
						&& testPlanName.contains("MPEG-2 Program Test Plan")
						&& testPlanName.contains("MPEG-2 Transport Test Plan")
						&& testPlanName.contains("Material eXchange Format (MXF) Test Plan")){
					flag=flag+1;
				}
			
			
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility()
				.getBatonPopup();
		
		this.clickonCheckedButtonTestPlan(webelementpop,"General eXchange Format (GXF) Test Plan");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "ok");
		//Clicking on Search Button
		List<WebElement> web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("a",wb);
		for(WebElement e:web){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(
						" [ REPORT | searchTasks ] : Clicking done on the Search "
								+ e.getText()
										.trim() + " .. ",
						1,
						"EQ",
						WebUtility.accessWebUtility().clickElement(
								e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		List<String> internalList = new ArrayList<String>();
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size() == 4 && internalList.contains("trailer.gxf")&& internalList.contains("Profile.gxf")&& internalList.contains("THURSDAY MOVIES men in black v2.gxf")){
			flag=flag+1;
			
			}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : As you will start typing the initial characters,the testplan will get sorted out, Now when you will delete a character,then the testplan list will get refreshed automatically and the user is able to select the desired testplan ", 1, "EQ", flag, 3);
		
		
	
	}
		
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}
	private void clickonCheckedButtonTestPlan(WebElement wbObj , String value){
		
		//Adding the code to change the pop up test plan count from 12 to 50 
		
		wbObj=SuiteUtility.accessSuiteUtility().getBatonPopup();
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
												if(elem2.getTagName().equals("input") && elem2.getAttribute("type").equals("checkbox")){
													TLM.accessTLM()
													.addReport(
															" [ Folders | Click on checkbox Button ] : Clicking done on the "
																	+ elem2.getAttribute("type") + " .. ",
															1,
															"EQ",
															WebUtility.accessWebUtility()
																	.clickElement(elem2) == 1 ? 1 : 0, 1);
													                                                return ;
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
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y324.",1);
     }
}


