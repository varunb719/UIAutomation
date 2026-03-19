package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y303 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the functionality of 'Modify' button on Search page>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y303");
		attributeMap.put("SVN_REVISION","69845");	
	}
	
	public POS_GUI_Y303 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y303.",1);
		
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> list1=new ArrayList<String>();
		list1.add("Mooosquito Noises TestPlan");
		map1.put("Test Plan Name", list1);
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size() == 2 && internalList.contains("CMXC07053_TEST_ERRORFIELD_RINGING")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on All test plans should be shown selected on the search page "
					, 1, "EQ", 1, 1);
			
			}
		else{
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : user is able to search on All test plans should be shown selected on the search page"
				, 1, "EQ", 0, 1);
		}
		//Now modify code
		Browser.getBrowserInstance().delay(5);
		List<WebElement> l= new ArrayList<WebElement>();
		ElementParser elementparser = ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			l=ElementParser.accessParser().getListOfElements("span", wb);
			for(WebElement elem: l){
				if(null!=elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Modify"))){
				WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
			Browser.getBrowserInstance().delay(5);
			elementparser = ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM");
			 wb = elementparser.getElementObj();
			 
			 map1 = new TreeMap<String, ArrayList<String>>();
				 list1=new ArrayList<String>();
				list1.add("Mooosquito Noises TestPlan");
				list1.add("General eXchange Format (GXF) Test Plan");
				map1.put("Test Plan Name", list1);
			 
			 for(String s:map1.keySet()){
					if(s.equals("Test Plan Name")){
						for(WebElement e: ElementParser.accessParser().getListOfElements("img", wb)){
							if(null!=e.getAttribute("src") && e.getAttribute("src").contains("/resource/image/base/planner/testplan_generic_normal.svg")){
								WebUtility.accessWebUtility().clickElement(e);
							      break;
							}
						}
						
						WebElement	webelementpop = SuiteUtility.accessSuiteUtility()
								.getBatonPopup();
						for(String s3:map1.get(s)){
//							WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, s3, "CheckBox", "ON", "Backward");
						this.clickonCheckedButtonTestPlan(webelementpop, s3);
						
						
						}
						WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "ok");
						
					}
			 }
			 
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
				internalList.clear();
				internalList = this.conditionCheck();
				if(internalList.size() == 4 &&  internalList.contains("Profile.gxf")
						&& internalList.contains("THURSDAY MOVIES men in black v2.gxf")
						&& internalList.contains("trailer.gxf")){
					this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Search Result should be based on the test plan seleted at the 2nd time "
							, 1, "EQ", 1, 1);
					
					}
				else{
				this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :Search Result should be based on the test plan seleted at the 2nd time "
						, 1, "EQ", 0, 1);
				}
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
		/**
		 * This method is used to deselect the previous test plan and select the new one.
		 */
		private void clickonCheckedButtonTestPlan (WebElement wbObj, String value) {
			// Adding the code to change the pop up test plan count from 12 to 50
			for (WebElement element : ElementParser.accessParser().getListOfElements("option", wbObj)) {
				System.out.println("The value of the qc option is   " + element.getText());
				if (element.getText().equals("50")) {
					TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : " + "Row per page 50 selected " + " .. ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
					break;
				}
			}

			Browser.getBrowserInstance().delay(10);

			wbObj = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plans");
			try {
				for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wbObj)) {
					Table objTable = new Table(tab);
					try {
						for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
							System.out.println("The Element in the " + ele.getText());
							if (ele.getText().equalsIgnoreCase(value)) {
								try {
									int row = objTable.getRowCount();
									int col = objTable.getColCountOfRow(row - 1);
									for (int i = 0; i < row; i++) {
										for (int j = 0; j < col; j++) {
											for (WebElement elem1 : objTable.getElementObjListOfCell(i, 0)) {
												for (WebElement elem2 : objTable.getElementObjListOfCell(i, j)) {
													boolean select = false;
													if (elem2.getTagName().equals("input")
															&& elem2.getAttribute("type").equals("checkbox")) {
														select = elem2.isSelected();
														if(select == false) {
															TLM.accessTLM().addReport(
																	" [ Folders | Click on Radio Button ] : "
																			+ "Clicking done on the "
																			+ elem2.getAttribute("type") + " .. ",
																	1, "EQ",
																	WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1
																			: 0,
																	1);
															select = elem2.isSelected();
															System.out.println("The value of select is   " + select);
															if (select == false) {
																TLM.accessTLM().addReport(
																		" [ REPORT | Testcase ] : Clicking done on Second Time for  label of "
																				+ " Test Plan  .. ",
																		1, "EQ",
																		WebUtility.accessWebUtility().clickElement(elem2) == 1
																				? 1 : 0,
																		1);

															}
															return;
														}else {
															TLM.accessTLM().addReport(
																	" [ Folders | Click on Radio Button ] : "
																			+ "Clicking done to deselect test plan. "
																			+ elem2.getAttribute("type") + " .. ",
																	1, "EQ",
																	WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1
																			: 0,
																	1);
															select = elem2.isSelected();
															System.out.println("The value of select is   " + select);
															if (select == true) {
																TLM.accessTLM().addReport(
																		" [ REPORT | Testcase ] : Clicking done on Second Time to deselect the tesplan with label "
																				+ " Test Plan  .. ",
																		1, "EQ",
																		WebUtility.accessWebUtility().clickElement(elem2) == 1
																				? 1 : 0,
																		1);

															}
															return;
														}
													}
												}
											}
										}
									}
								} catch (Exception e) {
								}
							}
						}
					} catch (Exception e) {
						// System.out.println("Inner Row error");
					}
				}
				TLM.accessTLM().addReport(" [ Folders |Test Plan]Test Plan Does not exist ......", 1, "EQ", 0, 1);
				return;
			} catch (Exception e) {
				// System.out.println("Exception occured while iterrating the loop
				// ");
			}
		
		}
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y303.",1);
     }
}


