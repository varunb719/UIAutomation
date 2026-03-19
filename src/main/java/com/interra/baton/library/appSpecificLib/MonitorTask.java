package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class MonitorTask {
	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private XmlRpcClient AdminBaton;
	private static MonitorTask objMonitorTask = null;

	// Class constructor declared here
	private MonitorTask() {
	this.objBrowser = Browser.getBrowserInstance();
	this.driver = this.objBrowser.getDriverInstance();
	}

	public static MonitorTask accessMonitorTask() {
		if (objMonitorTask == null) {
			synchronized (MonitorTask.class) {
				if (objMonitorTask == null) {
					objMonitorTask = new MonitorTask();
					}
				}
			}
		return objMonitorTask;
		}
		
		
		public void gotoSelectedTaskPages(String Selected){
		/**<This method move to selected Task Pages Under Task Tab.>
		Usage :  MonitorTask.accessMonitorTask().gotoSelectedTaskPages()
		*/
		this.objBrowser.objTLM.addReport("ALB [Task :: gotoSelectedTaskPages] : This API takes user to selected Task Pages.", 1);
		
		this.selectoptionfromTaskDropDown(Selected);
		
//		switch(Selected){
//		
//		case "Pending Tasks for Review" : this.selectoptionfromTaskDropDown("Tasks/Tasks/Review");
//				                          break;
//		case "Tasks in Queue" :           this.selectoptionfromTaskDropDown("Tasks/Tasks/Queue");
//				                          break;
//		case "Tasks in Progress" :        this.selectoptionfromTaskDropDown("Tasks/Tasks/Progress");
//				                          break;
//		case "All Tasks" :                this.selectoptionfromTaskDropDown("Tasks/Tasks/All");
//				                          break;
//		default : System.out.println("Wrong Input");
//		}
        Browser.getBrowserInstance().delay(5);
        }
			
			
			/**
			 * This Method is used to Reschedule Task on All Task Page
			*/
			public void performRescheduleActionOnAllTask(String[] TaskName, String Parameter, String RescheduleTestPlan,int tab, String priority){
				/**
				 * This Api is used to Reschedule and Reschedule With function
				 * @Parameters:Array of Task Name for which user want to perform action
				 *        Parameter: Reschedule or Reschedule with
				 *        ReseduleTestPlan:This Parameter as TestPlan Name for Reschedule With else as "NULL";
				 *        tab:for Report either by a tab space
				 *        
				 *  @Usage:
				 *    String [] filename={"A","B"};
				 *        MonitorTask.accessMonitorTask().performActionOnAllTask(filename,"reschedule With","ABCTESTPLAN",1);      
				 */
				if(Parameter.equals("Reschedule With") && RescheduleTestPlan ==null){
					TLM.accessTLM().addReport("Monitor Task | Reschedule File : Test Plan name would be required in case of RESCHEDULE WITH.", 1,"EQ",1,0);
					return;
				}
				else if (Parameter.equals("Reschedule")){
					TLM.accessTLM().addReport("Monitor Task | Reschedule File : Rescheduling File with old Test Plan. Test Plan would be changed in case of RESCHEDULE WITH.", 1);
					TLM.accessTLM().addReport("Monitor Task | Reschedule File : Clicking Done on Reschedule Button .", 1, "EQ", (WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE")) == 1 ) ? 1:0, 1);
				}
				else if(Parameter.equals("Reschedule With")){
					int flag = WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_ARROW"));
					TLM.accessTLM().addReport("Monitor Task | Reschedule File : Clicking Done on Arrow .", 1, "EQ", flag, 1);
					int flag1 = WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_WITH"));
					TLM.accessTLM().addReport("Monitor Task | Reschedule File : Clicking Done on Reschedule With .", 1, "EQ", flag1, 1);
					WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
					if(priority == null) 
						priority="Normal";

					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Priority",1,"EQ",
								WebUtility.accessWebUtility().clickElement(MonitorTask.accessMonitorTask().setPriorityforRescheduleTask(priority)) == 1 ? 1 : 0, 1);
					
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, RescheduleTestPlan, "RadioButton", "ON", "Backward");
					WebUtilityNew.accessWebUtilityNew().selectPopupFormButton(webelementpop, "ok");
				}
				
			}
			
			/*******
			 * sets the priority for the next rescheduled task by input of priority
			 * @param label as "Low", "High", "Urgent", "Immediate" and "Normal"
			 * @return
			 */
			public WebElement setPriorityforRescheduleTask(String label)
			{	
				System.out.println(SuiteUtility.accessSuiteUtility().getValue(label));
				String xpath = "//select[@data-dojo-attach-point='prioritydd']//option[text()='"+SuiteUtility.accessSuiteUtility().getValue(label)+"']";
				return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			}
			
			/**
			 * This Method is used to Perform Different Action on Task such as Delete All Recently Completed Tasks,Delete All Tasks
			 * Abort All Running Tasks etc
			 * 
			 */
			public void adminAction(String actionName){
				/**
				 * This Method is used to perform Admin action which are present on right side 
				 * @Params: action name is passed as String
				 * @Usage:
				 *      MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
				 *  or  MonitorTask.accessMonitorTask().adminAction("Delete All Recently Completed Tasks");    
				 */
				
				this.objBrowser.objTLM
				.addReport("ALB [Task::actionOnTask] : This API is used to take Action on Task ......", 1);
				if(master.UI_REST == "UI") {
					SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
					SuiteUtility.accessSuiteUtility().waitForPageLoading();
					for(WebElement element: ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser()
							.processElementAsForm("TASK_PAGE_ACTION").getElementObj())){
						SuiteUtility.accessSuiteUtility().waitForPageLoading();
						System.out.println(SuiteUtility.accessSuiteUtility().getValue("Administrative Actions"));
						System.out.println(element.getAttribute("title"));
						if(null!=element.getAttribute("title") && element.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Administrative Actions"))){
	                       TLM.accessTLM().addReport("Report|Testcase]: Clicked on Actionname button", 1,"EQ",
	                    		   			WebUtility.accessWebUtility().clickElement(element) == 1 ? 1:0 ,1);
	                    break;
						}
					}
					
					for(WebElement e:ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj())){
							System.out.println(SuiteUtility.accessSuiteUtility().getValue(actionName));
							System.out.println("e = " + e.getText());
						      if(e.getText().equals(SuiteUtility.accessSuiteUtility().getValue(actionName))){
						    	  Browser.getBrowserInstance().delay(2);
						    	  try{
						    		  TLM.accessTLM().addReport("Report|Testcase]: Clicked on Action name button", 1,"EQ",
		                    		   			WebUtilityNew.accessWebUtilityNew().clickElement(e) == 1 ? 1:0 ,1);
						    	  }catch(Exception exe){
						    		  System.out.println(exe.toString());
						    	  }
						    	  WebElement webelementpop = SuiteUtility.accessSuiteUtility()
						  				.getBatonPopup();
						    	  TLM.accessTLM()
									.addReport(
											" [ MonitorTask | Task Action ] : Clicking done on the "
													 + " ....",
											1,
											"EQ",
											WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton") == 1 ? 1 : 0, 1);
						      return;
						      
						      
						      }
						}
				}else if(master.UI_REST == "REST") {					
					 	ArrayList<String> mediaFilePathList = new ArrayList<>();
					    HashMap<String, Object> actionMap = new HashMap<>();
					    
					    if (actionName.equals("Delete All Completed Tasks")) {
					    	actionName = "delete_all_completed";
					    } else if (actionName.equals("Abort All Running Tasks")) {
					    	actionName = "abort_all_running";
					    }
					    else if(actionName.equals("Delete All Tasks")) {
					    	actionName = "delete_all";
					    }
					    else if(actionName.equals("Delete All Aborted Tasks")) {
					    	actionName = "delete_all_aborted";
					    }
					    else if(actionName.equals("Cancel All Tasks In Queue")) {
					    	actionName = "cancel_all_ready";
					    }
					    else if(actionName.equals("Reschedule All Aborted Tasks")) {
					    	actionName = "reschedule_all_aborted";
					    }
					    else if(actionName.equals("Reschedule All Cancelled Tasks")) {
					    	actionName = "reschedule_all_cancelled";
					    }
					    
					    
					    
					    
					    else {
					        System.out.println("Unknown action selected: " + actionName);
					        return; 
					    }
					    actionMap.put("action", actionName); 
					    RestApiCaller.accessRestApiCaller().actionOnAllTask(mediaFilePathList, actionMap, null);
					    WebUtility.accessWebUtility().refreshBrowser();
					    SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

				}
				}
					
			
			
		/**
		 * This Method is used to Cancel or Change the Priority of the Task present in Queue
		 */
			public void changePriorityOfTaskInQueue(ArrayList<String> list,String action,String priorityYN){
				/**
				 * This Method is used to Cancel or Change the Priority of the Task Present in Queue
				 * @Params: String List : Name of the Task to be Cancel or Change Priority
				 *          Action : Change Priority or Cancel
				 *          priorityYN : Priority to be changed or for Cancel pass Yes or no
				 *          
				 * @Usage:  List<String> list= new ArrayList<String>();
				 *          list.add("A");
				 *          MonitorTask.accessMonitorTask().actionTaskInQueue(list,"Change Priority","Immediate");
				 *          or For Cancel Task
				 *          MonitorTask.accessMonitorTask().actionTaskInQueue(list,"Cancel","Yes");      
				 */
				
				this.objBrowser.objTLM
				.addReport("ALB [Task::actionTaskInQueue] : This API is used to perform action on Task in Queue ......", 1);
//				this.selectoptionfromTaskDropDown("Tasks/Tasks/Queue");
				Navigator.navigateTo("Tasks in Queue");
				
				//TODO: Need to Reduce the time duration as UI stable
				Browser.getBrowserInstance().delay(10);
				ElementParser elementparser = ElementParser.accessParser()
						.processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				//Added this code so that Drop Down can be Removed from Screen
				for(WebElement element:ElementParser.accessParser().getListOfElements("ALL", wb)){
					if(null!=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("search") ){
						element.click();
						break;
					}
				}
				for(String Task:list){
					WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
				}
				
				if(action.equals("Change Priority")){
					
					for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						if (elem.getAttribute("class").equals("arrowicon")) {
							TLM.accessTLM().addReport(
									" [ REPORT | Change Priority ] : Clicked on [ Change Priority ] Button... ", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						           break;
						}
							
					}
					for (WebElement ele : ElementParser.accessParser().getListOfElements("a",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						if (ele.getText().equalsIgnoreCase(SuiteUtility.accessSuiteUtility().getValue(priorityYN))) {
								TLM.accessTLM().addReport(
										" [ REPORT | changesCheckerPriority ] : Clicked on " + ele.getText()
												+ " Button... ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
								break;
								}
						
					}
				}
				
				else{
					
					WebElement web= ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
					WebUtility.accessWebUtility().selectPopupFormButton(web, "cancelbtn");
					//TODO:Pop up is not coming so Yes Command will not be working as of now as soon as pop up appears further code will be writtern
					if(priorityYN.equalsIgnoreCase("Yes")){
						
					}
					else{
						
					}
					
				}
				
			}
			
			/**
			 * This Method is used to Abort the Task present in Task in Progress
			 */
			
			public void abortTaskInProgress(ArrayList<String> list){
				/**
				 * This Method is used to Abort the Task Present in Task in Progress
				 * @Params: String List : Name of the Task to be Aborted
				 *          
				 *          
				 * @Usage:  List<String> list= new ArrayList<String>();
				 *          list.add("A");
				 *          MonitorTask.accessMonitorTask().actionTaskInProgress(list);
				 */
				this.objBrowser.objTLM
				.addReport("ALB [Task::actionTaskInProgress] : This API is used to perform action on Task in Progress ......", 1);
			
//			this.selectoptionfromTaskDropDown("Tasks/Tasks/Progress");
				MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Progress");
			//TODO: Need to Reduce the time duration as UI stable
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser = ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			//Added this code so that Drop Down can be Removed from Screen
//			for(WebElement element:ElementParser.accessParser().getListOfElements("ALL", wb)){
//				if(null!=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("search") ){
//					element.click();
//					break;
//				}
//			}
			for(String element:list){
//				WebUtility.accessWebUtility().editFormElementForLabel(wb, element, "CheckBox", "ON", "Backward");
				SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText(element);
			}
			WebUtility.accessWebUtility().selectPopupFormButton(wb, "abortbtn");
			
			WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(), "OK");
			
			}
			
			
			/**
			 * This Method is used to Click on Corresponding Radio Button of Test Plan
			 * Usage : Inside another method of class 
			 */
			
			private void clickonRadioButtonTestPlan(WebElement wbObj , String value){
		        for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wbObj )){
		            Table objTable = new Table(tab);
		            for(WebElement ele : objTable.getElementObjListOfCell(0, 1) ){
		                if(ele.getText().equals(value)){
		                    try{
		                        int row = objTable.getRowCount();
		                        int col = objTable.getColCountOfRow(row-1);
		                        for(int i =0; i<row;i++){
		                            for(int j=0; j<col; j++){
		                                for(WebElement elem1 : objTable.getElementObjListOfCell(i,0) ){

		                                        for(WebElement elem2 : objTable.getElementObjListOfCell(i,j) ){
		if(elem2.getTagName().equals("input") && elem2.getAttribute("type").equals("radio")){
		TLM.accessTLM()
		.addReport(
				" [ Monitor Task | Click on Radio Button ] : Clicking done on the "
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
		    }
			
			/**
			 * This Method is used to select the value from dropdown of Task
			 * Inside other method This method has to be called and passing a parameter in it menu items
			 */
			public void selectoptionfromTaskDropDown(String nameAttribute){
				/*************************************************************
				 * <Click on drop down and select the required option on alert drop down.>
				 * 
				 * Parameter : "menuitem" = "Planner/Alerts/Alerts"
				 * 		 
				 * Calling : this.selectoptionfromAlertssDropDown("Planner/Alerts/Alerts");
				 *************************************************************/
				int flag = 0;
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				Browser.getBrowserInstance().delay(5);
				for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",
						ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
					if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Tasks"))) {
						WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
						ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
						WebElement wb = elementparser.getElementObj();
						List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
						for (WebElement element : elemList) {
							if (null != element.getAttribute("name") && element.getAttribute("name").equals(SuiteUtility.accessSuiteUtility().getValue(nameAttribute))) {
								TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "
							+ element.getAttribute("name").trim() + " .. ",1,"EQ",
							WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
								flag = 1 ;
								break;
								}
							}
						if(flag == 1 )
							break;
						}
					}
				}
			
			/**
			 * This Method is used to Search Task with deifferent Parameters
			 * @param map
			 * @param map1
			 * @param includeConformationCheck
			 * @throws NullPointerException
			 */
			public void searchTasks(TreeMap<String,String> map,TreeMap<String,ArrayList<String>> map1,String includeConformationCheck) throws NullPointerException{
				/**
				 * Usage:
				 *   Map contains File Name ,Task ID ,Comment ,File Path ,Start Date, End Date
				 *   Map1 contains Result,Result after Review, Status,Priority,Watch Folder,Smart Folder,Content Location,Test Plan Checker,User Name ,Group Name,Video/images:,Audio
				 *   TreeMap<String , String> map= new TreeMap<String, String>();
  				 *	 map.put("File Name:", "Interra");
  					 map.put("File Path:","\\\\192.168.4.150");
  					 map.put("Task ID:", "Syttems");
  					 map.put("Keyword:", "This is in the Inteeraaa");
  					 map.put("End Date:", "2016-07-07");
  					 map.put("Start Date:", "2016-07-04");
  					 TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
  						// List for Result
  					 ArrayList<String> list=new ArrayList<String>();
  					 list.add("Unknown");
  					 list.add("Incomplete");
  						// Put value under map
  					 map1.put("Result:", list);
  						//list for Result After Review
  					 ArrayList<String> list1=new ArrayList<String>();
  					 list1.add("Failure");
  					 list1.add("Warning");
  					 map1.put("Result After Review:", list1);
  						//list of chcker
  					 ArrayList<String> list2=new ArrayList<String>();
  					 list2.add("192.168.4.91@9000");
  					 map1.put("Checker:", list2);
  						//for Content Location:
  					 ArrayList<String> list3=new ArrayList<String>();
  					 list3.add("\\\\192.168.4.41\\batonguiautomation_shared\\batondump\\watchdump\\quar_1");
  					 list3.add("\\\\192.168.4.41\\batonguiautomation_shared\\batondump\\watchdump\\watch_1");
  					 map1.put("Content Location:", list3);
  							//for Smart Folder:
  					 ArrayList<String> list4=new ArrayList<String>();
   					 list4.add("\\\\192.168.4.41\\batonguiautomation_shared\\batondump\\watchdump\\quar_1");
    				 list4.add("\\\\192.168.4.41\\batonguiautomation_shared\\batondump\\watchdump\\watch_1");
  					 map1.put("Smart Folder:", list4);
  
  							//for Audio
  					 ArrayList<String> list5=new ArrayList<String>();
  					 list5.add("High Frequency Noise");
  					 list5.add("EBU Loudness");
  					 map1.put("Audio:", list5);
  						//For video images
  					 ArrayList<String> list6=new ArrayList<String>();
  					 list6.add("Moire Pattern");
  					 list6.add("Blurriness");
  					 map1.put("Video/Image:", list6);
  
  			@Usage:
  					MonitorTask.accessMonitorTask().searchTasks(map,map1, "ON"); 
				 */
				
				
				this.objBrowser.objTLM.addReport("ALB [Task::searchTasks] : This API is used to Search task as per the field provided.", 1);
//				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				Navigator.navigateTo("TASKS");
				Browser.getBrowserInstance().delay(5);
				System.out.println(SuiteUtility.accessSuiteUtility().getValue("Search"));
				for (WebElement elem : ElementParser.accessParser().getListOfElements("a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
					if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim(),1,"EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
						}
					}
				Browser.getBrowserInstance().delay(5);
				
				//To hide the Search Page left side 
				ElementParser elementparser4 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb4 = elementparser4.getElementObj();
				List<WebElement> l= new ArrayList<WebElement>();
				l=ElementParser.accessParser().getListOfElements("ALL", wb4);
				for(WebElement e:l){
					if(null!=e.getAttribute("title") && e.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Hide Saved Searches"))){
						e.click();
						break;
					}
				}
				
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
                
				// Calling method for setting the Value
				this.searchValue(map, map1, includeConformationCheck);
				
				
				//Clicking on Search Button
//				List<WebElement> web= new ArrayList<WebElement>();
//				web=ElementParser.accessParser().getListOfElements("a",wb);
//				for(WebElement e:web){
//					if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
//						TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search "+ e.getText().trim(),1,	"EQ",
//								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
//						break;
//					}
//				}
				
				TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
						WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);
			}
			
			
	/**
	 * This is the Internal Method called for Filling the Data in Search Criteria
	 */
			public void searchValue(TreeMap<String,String> map,TreeMap<String,ArrayList<String>> map1,String includeConformationCheck){
				
				List<WebElement> l= new ArrayList<WebElement>();
				ElementParser elementparser = ElementParser.accessParser()
						.processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				
				if(includeConformationCheck.equalsIgnoreCase("ON")){
					l=ElementParser.accessParser().getListOfElements("input", wb);
					for(WebElement e:l){
						if(null!=e.getAttribute("name") && e.getAttribute("name").equals("conformance")){
							e.click();
							break;
						}
					}
				
				}
				
				if(!map.equals(null)){
					for(String s:map.keySet()){
						if(s.equals("Keyword")){
							WebUtility.accessWebUtility().editFormElementForLabel(wb, s, "Textarea",map.get(s), "Forward");
							break;
						}
						if(s.equals("Start Date and Time")||s.equals("End Date and Time")){
							//WebUtility.accessWebUtility().editFormElementForLabel(wb, s, "Edit",map.get(s), "Forward");
							int flag=0;
							String name=null;
							if(s.equals("Start Date and Time")){
								name="startdate";
							}else{
								name="enddate";
							}
							outerloop:
							for(WebElement e:ElementParser.accessParser().getListOfElements("ALL",wb)){
								if(null!=e.getAttribute("for") && e.getAttribute("for").equalsIgnoreCase(name)){
									flag=1;
									}
									if(flag==1 && e.getAttribute("data-dojo-attach-point")!=null && e.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")
											&& e.getAttribute("role")!=null && e.getAttribute("role").equals("textbox") && e.getAttribute("type")!=null && e.getAttribute("type").equals("text") ){
										e.click();
										e.clear();
										e.sendKeys(map.get(s));
										for(WebElement elem:ElementParser.accessParser().getListOfElements("label",wb)){
											if(null!=elem.getAttribute("for") && elem.getAttribute("for").equalsIgnoreCase(name)){
											elem.click();
											break outerloop;
												}
										}
									}
									
							}
						}
						else {
							WebUtility.accessWebUtility().editFormElementForLabel(wb, s, "Edit",map.get(s).trim(), "Forward");
							for(WebElement e:ElementParser.accessParser().getListOfElements("ALL",wb)){
								if(null!=e.getAttribute("class") && e.getAttribute("class").equalsIgnoreCase("dijitReset dijitArrowButtonInner")){
									e.click();
									e.click();
									break;
								}
								
							}
						}
					}
					
				}
				if(!map1.equals(null)){
				
					for(String s:map1.keySet()){
						if(s.equals("Test Plan Name")){
							for(WebElement e: ElementParser.accessParser().getListOfElements("img", wb)){
//								if(null!=e.getAttribute("src") && e.getAttribute("src").contains("/resource/image/new_image/planner/testplan_generic_normal.png")){
								if(null!=e.getAttribute("src") && e.getAttribute("src").contains("/resource/image/base/planner/testplan_generic_normal.svg")){	
								WebUtility.accessWebUtility().clickElement(e);
								      break;
								}
							}
							
							WebElement	webelementpop = SuiteUtility.accessSuiteUtility()
									.getBatonPopup();
							for(String s3:map1.get(s)){
//								WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, s3, "CheckBox", "ON", "Backward");
							this.clickonCheckedButtonTestPlan(webelementpop, s3);
							
							
							}
							WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "ok");
							
						}
						else{
							elementparser = ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM");
							wb = elementparser.getElementObj();
						WebUtility.accessWebUtility().editFormElementForLabel(wb, s, "ToggleArrowButton", "", "Forward");
						Browser.getBrowserInstance().delay(2);
					ElementParser	elementparser1 = ElementParser.accessParser().processElementAsForm("SEARCHTASK");
					WebElement	wb1 = elementparser1.getElementObj();
					for(String s1:map1.get(s)){
						List<WebElement> list= new ArrayList<WebElement>();
						list=ElementParser.accessParser().getListOfElements("td", wb1);
						
						for(WebElement element:list){
							System.out.println("The value of the element   "+element.getText());
							System.out.println("The value under the element is   "+element.getAttribute("class"));
							if(element.getText().equals(SuiteUtility.accessSuiteUtility().getValue(s1))){
						
								TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the "+ element.getText().trim() + " .. ",1,	"EQ",
										WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
								break;
							}
						}
					}
						
						
					}
					}
						
				}
			}
			
			
			/**
			 * This Method  is used to Saved the Search criteria 
			 */
			public void saveSearchCriteria(TreeMap<String,String> map,TreeMap<String,ArrayList<String>> map1,String includeConformationCheck,String name){
				/**
				 * This API is used to save the Search Query before clicking on Search Value
				 * @Parameters:
				 *         The Parameter is same as given in "searchTasks" API with extra Parameter as name to be given for search Query
				 * @Usage:
				 *      MonitorTask.accessMonitorTask().saveSearchCriteria(map,map1,"ON");   
				 */
				this.objBrowser.objTLM
				.addReport("ALB [Task::searchTasks] : This API is used to Save Serach task query as per the field provided ......", 1);
				SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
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
				
				ElementParser elementparser = ElementParser.accessParser()
						.processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
                
				// Calling method for setting the Value
				this.searchValue(map, map1, includeConformationCheck);
				/**
				 * TODO:Testing of value
				 */
//				List<WebElement> web= new ArrayList<WebElement>();
//				web=ElementParser.accessParser().getListOfElements("a",wb);
//				for(WebElement e:web){
//					if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
//						TLM.accessTLM().addReport(
//								" [ REPORT | searchTasks ] : Clicking done on the Search "
//										+ e.getText()
//												.trim() + " .. ",
//								1,
//								"EQ",
//								WebUtility.accessWebUtility().clickElement(
//										e) == 1 ? 1 : 0, 1);
//						break;
//					}
//				}
				
				TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
						WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);
				
				
				Browser.getBrowserInstance().delay(10);
				 elementparser = ElementParser.accessParser()
						.processElementAsForm("CENTER_FORM");
				wb = elementparser.getElementObj();
				List<WebElement> l= new ArrayList<WebElement>();
				l=ElementParser.accessParser().getListOfElements("span", wb);
				for(WebElement elem: l){
					if(null!=elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Save Search"))){
					WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				
				WebElement webpopup=SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				WebUtility.accessWebUtility().editFormElementForLabel(webpopup, "Name", "Edit", name, "Forward");
				
				Browser.getBrowserInstance().delay(5);
				WebUtility.accessWebUtility().selectPopupFormButton(webpopup, "save");
				//TODO: To Remove the Second Click as UI becomes Stable
				try
				{
					for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='"+SuiteUtility.accessSuiteUtility().getValue("Save")+"']"))) {
						if(elem.isDisplayed())
						{
							WebUtility.accessWebUtility().clickElement(elem);
							TLM.accessTLM().addReport("Search Saved successfully!!!",1);
							break;
						}
					}
				}
				catch(Exception e)
				{
					TLM.accessTLM().addReport("Search Saved successfully!!!",1);}
			}
			
			/**
			 * This Method is used to delete the Saved Query in Search Page
			 */
			public void deleteSearchQuery(String searchQueryName){
				/**
				 * This method is used to Delete a a save Query in search page 
				 * @Parameters: Name of the Query which is need to be Deleted
				 * @Usage:
				 *    MonitorTask.accessMonitorTask().saveSearchCriteria("searchQueryName");  
				 */
				
				this.objBrowser.objTLM
				.addReport("ALB [Task::searchTasks] : This API is used to delete  save serach task query ......", 1);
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
				
				ElementParser elementparser = ElementParser.accessParser()
						.processElementAsForm("DELETESEARCHQUERY");
				WebElement wb = elementparser.getElementObj();
				for(WebElement elem:ElementParser.accessParser().getListOfElements("span", wb)){
					if(null!=elem.getAttribute("searchname") && elem.getAttribute("searchname").equals(searchQueryName)){

						TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the Delete Button for  "
										+  searchQueryName + "..... ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem) == 1 ? 1 : 0, 1);
				break;
					}
				}
				
				WebElement webpopup=SuiteUtility.accessSuiteUtility().getBatonPopup();
				SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
				//WebUtility.accessWebUtility().selectPopupFormButton(webpopup, "okButton");
				
				
			}
			
			
			/********************************************************************************************************/
			public List<String> getAllTaskWithIncreasedTimeLimit(){
//				this.objBrowser.objTLM.addReport("ALB [Task::getAllTaskWithIncreasedTimeLimit] : "
//						+ "This API is used to getAllTaskWithIncreasedTimeLimit.", 1);
//				List<String> list = new ArrayList<String>();
//				int flag = 0;
//				int exit = 0;
//				/**********************************************/
//				
//				while(flag < 11){
//					int bit = 0;
//					SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//					Browser.getBrowserInstance().delay(2);
//					for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
//							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
//						if(elem.getText().equals("There are no Tasks to display.")){
//							System.out.println("Waiting for task.");
//							bit = 1;
//							break;
//							}
//						}
//					if(bit == 1){
//						flag += 1 ;
//						for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
//								ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
//							if (elem.getText().trim().equals("Profiles")) {
//								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Profiles page.",
//										1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//								break;
//								}
//							}
//						}else{
//							flag = 12;
//						}
//					}
//				/**********************************************/
//				if(flag == 11){
//					System.out.println("File not get scheduled.");
//					exit = 1;
//					}else{
//						System.out.println("Some files get scheduled.");
//						}
//				/**********************************************/
//				Browser.getBrowserInstance().delay(10);
//				if(exit == 0){
//					int count = 1;
//					int fileNumber = 0 ;
//					do{
//						fileNumber = count-1;
//						count = 0;
//						SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//						Browser.getBrowserInstance().delay(2);
//						for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
//								ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
//							if(elem.getAttribute("type").equals("checkbox")){
//								count +=1 ;
//								}
//							}
//						for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
//								ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
//							if (elem.getText().trim().equals("Profiles")) {
//								TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Profiles page.",
//										1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//								break;
//								}
//							}	
//					}while(fileNumber != count-1);
//					/**************************************************/
//					SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//					int FileCol = -1;
//					for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
//							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
//						Table objTable = new Table(elem);
//						FileCol = objTable.getColIdxOfHeader("File");
//						if (FileCol > 0)
//							break;
//					}
//					
//					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
//							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
//						Table objTable = new Table(elemObj);
//						try {
//							list.add(objTable.getCellInstance(0, FileCol).getText()); 
//							}catch(Exception e){}
//					}
//				}
//					if(list.contains("File")){
//						list.remove("File");
//						return list;
//						}else {
//							return list;
//							}
				
				this.objBrowser.objTLM.addReport("ALB [Task::getAllTaskWithIncreasedTimeLimit] : "
						+ "This API is used to getAllTaskWithIncreasedTimeLimit.", 1);
				
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				
				Vector<String> list = new Vector<String>();
				ArrayList<String> names = new ArrayList<String>();
				Map<String, String > info = null;

				/**********************************************/
				AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
				int limitWaitTime = 0;
				String[] ids = null;
				while (limitWaitTime < 20) {

					try {
						list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
						// System.out.println(a.getClass());
						ids = list.toArray(new String[list.size()]);
						if (ids.length > 0) {
							break;
						} else {
							WebUtility.accessWebUtility().refreshBrowser();
							Browser.getBrowserInstance().delay(10);
							limitWaitTime += 1;
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}

				Object taskInfo = null;
				Vector TaskID = new Vector();
				for (String id : ids) {
					TaskID.addElement(id);
					try {
						taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
						info = (Map<String, String>)taskInfo;
						names.add(info.get("fileDisplayName"));
						TaskID.clear();
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				}
			return names;
				}
			
			public int checkIncreasedfile(String[] preids){
				Vector<String> list = new Vector<String>();
				String[] ids = null;
				int limitWaitTime = 0;
				int result = 0;
				do{
					try {
						list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
						ids = list.toArray(new String[list.size()]);
						if (ids.length > preids.length ) {
						result =	checkIncreasedfile(ids);
						break;
						} else {
							WebUtility.accessWebUtility().refreshBrowser();
							Browser.getBrowserInstance().delay(20);
							limitWaitTime += 1;
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					if(limitWaitTime == 5)
						result = 1;
				}while(limitWaitTime < 5);
				return result;
				
			}
			public List<String> getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF(){

				this.objBrowser.objTLM.addReport("ALB [Task::getAllTaskWithIncreasedTimeLimit] : "
						+ "This API is used to getAllTaskWithIncreasedTimeLimit.", 1);
				
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//				Browser.getBrowserInstance().delay(10);
				
				Vector<String> list = new Vector<String>();
				ArrayList<String> names = new ArrayList<String>();
				Map<String, String > info = null;

				/**********************************************/
				AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
				int limitWaitTime = 0;
				String[] ids = null;
				String[] finalids = null;
				int result = 0;
				int counter = 0;
				do{
					try {
						list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
						ids = list.toArray(new String[list.size()]);
						if (ids.length > 0 ) {
							counter = 1;
						} else {
							WebUtility.accessWebUtility().refreshBrowser();
							Browser.getBrowserInstance().delay(5);
							SuiteUtility.accessSuiteUtility().waitForPageLoading();
							limitWaitTime += 1;
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					if(counter == 1){
						result = checkIncreasedfile(ids);
					}
					if(result == 1)
						break;
					
				}while(limitWaitTime < 50);
				
				try {
					list.clear();
					list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
				} catch (Exception e){
					e.printStackTrace();
				}
				
				finalids = list.toArray(new String[list.size()]);
				
				Object taskInfo = null;
				Vector TaskID = new Vector();
				for (String id : finalids) {
					TaskID.addElement(id);
					try {
						taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
						info = (Map<String, String>)taskInfo;
						String rawValue = info.get("fileDisplayName");
				//	    String correctedValue = new String(rawValue.getBytes("ISO-8859-1"), "UTF-8");
					    names.add(rawValue);
//						names.add(info.get("fileDisplayName"));
						TaskID.clear();
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				}
			return names;
				}
			
			
			public boolean waitForExpectedFilesUsingAPI_For_SF(ArrayList<String> expectedFileNames) {
			    this.objBrowser.objTLM.addReport("ALB [Task::waitForExpectedFiles] : "
			            + "Waiting until expected task file names appear via API.", 1);

			    // ensure TASKS context like original method
			    SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

			    // defensive: if caller passed empty list, nothing to wait for -> return true
			    if (expectedFileNames == null || expectedFileNames.isEmpty()) {
			        return true;
			    }

			    // Use a set for O(1) lookups and removals
			    Set<String> remaining = new HashSet<>(expectedFileNames);

			    // Prepare baton (same approach as original)
			    AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

			    int limitWaitTime = 0;
			    int maxRetries = 50;      // same as original
			    Vector<String> list = new Vector<String>();

			    try {
			        // Main polling loop
			        do {
			            try {
			                list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
			            } catch (Exception e) {
			                // Log and continue -> will refresh & retry below
			                e.printStackTrace();
			                list = new Vector<String>();
			            }

			            String[] ids = list.toArray(new String[list.size()]);

			            if (ids.length == 0) {
			                // no tasks returned - refresh and wait as original
			                WebUtility.accessWebUtility().refreshBrowser();
			                Browser.getBrowserInstance().delay(5);
			                SuiteUtility.accessSuiteUtility().waitForPageLoading();
			                limitWaitTime += 1;
			            } else {
			                // there are some task ids - fetch info and check names
			                Vector<String> TaskID = new Vector<String>();
			                for (String id : ids) {
			                    // small micro-optimization: break early if none remaining
			                    if (remaining.isEmpty()) {
			                        return true;
			                    }

			                    TaskID.clear();
			                    TaskID.addElement(id);
			                    try {
			                        Object taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
			                        if (taskInfo instanceof Map) {
			                            @SuppressWarnings("unchecked")
			                            Map<String, String> info = (Map<String, String>) taskInfo;
			                            String rawValue = info.get("fileDisplayName");
			                            if (rawValue != null) {
			                                // if it's one of expected names, remove it from remaining
			                                if (remaining.contains(rawValue)) {
			                                    remaining.remove(rawValue);
			                                    this.objBrowser.objTLM.addReport(
			                                        "Found expected file: " + rawValue + " | remaining: " + remaining.size(), 1);
			                                }
			                            }
			                        }
			                    } catch (Exception ex) {
			                        // log and continue with next id
			                        ex.printStackTrace();
			                    }
			                }

			                // after scanning current set, if all found -> return true
			                if (remaining.isEmpty()) {
			                    return true;
			                }

			                // else wait & retry (same behavior as original when tasks exist but condition not met)
			                Browser.getBrowserInstance().delay(5);
			                SuiteUtility.accessSuiteUtility().waitForPageLoading();
			                limitWaitTime += 1;
			            }
			        } while (limitWaitTime < maxRetries);
			    } catch (Exception outer) {
			        outer.printStackTrace();
			    }

			    // timed out and some expected names were not found
			    if (!remaining.isEmpty()) {
			        this.objBrowser.objTLM.addReport(
			            "ALB [Task::waitForExpectedFiles] : Timed out. Missing files: " + remaining.toString(), 1);
			        return false;
			    }

			    return true;
			}

			
			
			
			
			
			public List<String> getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF(int limit){

				this.objBrowser.objTLM.addReport("ALB [Task::getAllTaskWithIncreasedTimeLimit] : "
						+ "This API is used to wait for task to come on task page", 1);
				
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				
				Vector<String> list = new Vector<String>();
				ArrayList<String> names = new ArrayList<String>();
				Map<String, String > info = null;

				/**********************************************/
				AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
				int limitWaitTime = 0;
//				int timer = 0;
				String[] ids = null;
				String[] finalids = null;
				int result = 0;
				int counter = 0;
				do{
					try {
						list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
						ids = list.toArray(new String[list.size()]);
						if (ids.length > 0 ) {
							counter = 1;
							this.objBrowser.objTLM.addReport("Found the first occurrence of file in " + limitWaitTime*10 + " seconds", 1);
						} else {
							WebUtility.accessWebUtility().refreshBrowser();
							Browser.getBrowserInstance().delay(10);
							limitWaitTime += 1;
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					if(counter == 1){
						result = checkIncreasedfile(ids);
					}
					if(result == 1)
						break;
					
				}while(limitWaitTime < limit);
				
				try {
					list.clear();
					list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
				} catch (Exception e){
					e.printStackTrace();
				}
				
				finalids = list.toArray(new String[list.size()]);
				
				Object taskInfo = null;
				Vector TaskID = new Vector();
				for (String id : finalids) {
					TaskID.addElement(id);
					try {
						taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
						info = (Map<String, String>)taskInfo;
						names.add(info.get("fileDisplayName"));
						TaskID.clear();
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				}
				
				
			return names;
				}
			
			
	public void waitForTaskFinished() {
		this.objBrowser.objTLM.addReport("ALB [Task::waitForTaskFinished] : This API is used to waitForTaskFinished.", 1);
		Object AllTask = null;
		Object TaskInProgress = null;
		Object TaskInQueue = null;
		int alltask = 0;
		int taskinprogress = 0;
		int taskinqueue = 0;
		int counter = 0;
		int secondCounter = 0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		do {
			try {
				AllTask = AdminBaton.execute("Tasks.allTasks", new Vector());
				ArrayList array = new ArrayList((Vector<String>) AllTask);
				alltask = array.size();
			} catch (Exception error) {
				System.out.println(error.toString());
			}
			try {
				TaskInProgress = AdminBaton.execute("Tasks.tasksInProgress", new Vector());
				ArrayList array = new ArrayList((Vector<String>) TaskInProgress);
				taskinprogress = array.size();
			} catch (Exception error) {
				System.out.println(error.toString());
			}
			try {
				TaskInQueue = AdminBaton.execute("Tasks.tasksInQueue", new Vector());
				ArrayList array = new ArrayList((Vector<String>) TaskInQueue);
				taskinqueue = array.size();
			} catch (Exception error) {
				System.out.println(error.toString());
			}
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
			}
			counter += 1;
			if (counter == 3600) {
				break;
			}
			if(taskinqueue == 0 && taskinprogress == 0 && alltask == 0 ){
				secondCounter += 1;
				if(secondCounter == 30 ){
					this.objBrowser.objTLM.addReport("No file comes for scheduling.",1);
					break;
				}
			}
		} while (alltask == 0 || taskinqueue != 0 || taskinprogress != 0);
		/*****************************************************************/
		if (counter == 3600) {
			this.objBrowser.objTLM
					.addReport("[ API | waitForTaskFinished ] : " + "All File not get completelly scheduled.", 1);
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			try {
				AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			} catch (Exception e) {
				System.out.println("No Task to delete");
			}
		} else {
			this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : " + "All File get completely scheduled.",
					1);
		}
		Navigator.navigateTo("TASKS");
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
	}
			
			
			
			/****** *****/
			public void waitForTaskFinished(ArrayList<String> list){
				int max = 0 ;
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				Browser.getBrowserInstance().delay(3);
				/*****************************************************/
				if(list.contains("Greater")){ // This is added for handling corner case : scheduling more than 12 task manually. 
					for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
						if(element.getText().equals("200")){
							TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : Row per page 200 selected.", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							break;
						}
					}
				}
				/*****************************************************/
				if(list.equals(null)){
					System.out.println("");
					return;
				}else if(list.size()>12){
					for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
						if(element.getText().equals("200")){
							TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : Row per page 200 selected.", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							break;
						}
					}
					Browser.getBrowserInstance().delay(3);
					SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				}
				Browser.getBrowserInstance().delay(2);
				int Exit = 0;
				int file = 0;
				do{
					file = 0;
					Exit = 0;
					for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
							ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
						if (elem.getText().trim().equals("Profiles")) {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Profiles page.",
									1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
							break;
							}
						}
					SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
 					for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
						try{
							if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("status")){
								if(elem.getAttribute("src").contains("status_finished")
										|| elem.getAttribute("src").contains("status_aborted")
										|| elem.getAttribute("src").contains("status_cancelled")){
									file ++;
									this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "+file+" Files get scheduled.",1);
									}else{
										Exit = 1;
										this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : Files is in Process State..",1);
										Browser.getBrowserInstance().delay(2);
										max ++;
										break;
										}
								}
							}catch(Exception e){
								}
						}
					if(Exit == 0){
						this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
								+ "All File ( "+ file +" ) get completed scheduled.",1);
						}
					if(max >180){
						break;
					}
					
					}while(Exit == 1);
				/*****************************************************************/
				if(max >180){
					this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
							+ "All File ( "+ file +" ) not get completelly scheduled.",1);
					AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
					try{
						AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
						} catch(Exception e){
							System.out.println("No Task to delete");
							}
					}
				
				Navigator.navigateTo("TASKS");
				Navigator.navigateTo("Profiles");
				Navigator.navigateTo("TASKS");
			}
				
			
			
//			public void waitForTaskFinished(){
//				int index = 0;
//				int fileNumber = 0;
//				List<String> list = new ArrayList<String>();
//				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//				/*************************************/
//				do{
//					Browser.getBrowserInstance().delay(5);
//					for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
//							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
//						try{
//							if(elem.getAttribute("type").equals("checkbox")){
//								fileNumber += 1;
//							}
//						}catch(Exception e){}
//						}
//					/*************************************/
//					int fileCount = 0;
//					index = 0;
//					do{
//						fileCount = 0 ;
//						SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//						for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//								ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
//							try{
//								if(elem.getAttribute("src").contains("status_finished")){
//									fileCount += 1 ;
//									}else if(elem.getAttribute("src").contains("status_aborted")){
//										fileCount += 1 ;
//										}else if(elem.getAttribute("src").contains("status_cancelled")){
//											fileCount += 1 ;
//											}
//								}catch(Exception e){
//									}
//							}
//						if(fileCount == (fileNumber - 1)){
//							System.out.println("All File get completed.");
//							}else{
//								System.out.println("Currently File scheduling.");
//								}
//						}while(fileCount < (fileNumber - 1));
//					/***************************************************/
//					SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//					for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
//						try{
//							if(elem.getAttribute("aria-label").equals("Go to next page")){
//								if(elem.getAttribute("tabindex").equals("-1")){
//									index= -1;
//								}else{
//									WebUtility.accessWebUtility().clickElement(elem);
//									}
//								}
//							}catch(Exception e){
//								}
//						}
//					}while(index >=0);
//				}
			
			/*
			 * This library is used for clicking on configure Column - 8.0 (Garima)
			 * 
			 */
			public void ClickOnConfigureColumn(){
				ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wbc = ConfigureColumnButton.getElementObj();
				for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
					if(e.getAttribute("title").contains(SuiteUtility.accessSuiteUtility().getValue("Configure Columns"))){
						TLM.accessTLM().addReport(" Clicked on configure button", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
			
			
			
			/*
			 * This Method is used to select the value from dropdown of Task
			 * Inside other method This method has to be called and passing a parameter in it menu items
			 */
			public void selectMenuOfTasksPage(String Tag) {
				this.objBrowser.objTLM.addReport("ALB [Alerts::gotoAlertsPage] : This API takes you to alerts page.", 1);
				switch(Tag){
				case "Pending Tasks for Review" :
					this.selectoptionfromTaskDropDown("Pending Tasks for Review");
					break;
				case "Tasks in Queue":
					this.selectoptionfromTaskDropDown("Tasks in Queue");
					break;
				case "Tasks in Progress" :
					this.selectoptionfromTaskDropDown("Tasks in Progress");
					break;
				default:
					break;
				}
			}
	
	/**
			###############################################################################################
			This APi is used to get the Report Preview Information
			
			##################################################################################################
			*/
			
			public TreeMap<String, TreeMap<String, String>>  getReportPreviewInfo(String streamName,String sectionReport ){
				/**
				 *
				 * @Return: 
				 *   This Method return a map containing all value corresponding to the particular sectionReport
				 * 
				 * @Parameter:String streamName: The File Name for which user wants to get Report Preview
				 *            String Section Report : This is used to get which report Preview i.e either "File Info" or "Task Information"
  				 * 
  				 * @Usage:
  				 *    For File Info:
  				 *      MonitorTask.accessMonitorTask().getReportPreviewInfo("Main Hoon Don.mp3", "File Info");
				 
				 *   For Task Information:
				 *      MonitorTask.accessMonitorTask().getReportPreviewInfo("Main Hoon Don.mp3", "Task Information") 
				 */
				
				
				
				
				
				this.getReportPreviewClick(streamName);
			
				TreeMap<String, String> innMap= new TreeMap<String, String>();
				TreeMap<String, TreeMap<String, String>> map=new TreeMap<String, TreeMap<String,String>>();
				WebElement web=SuiteUtility.accessSuiteUtility().getBatonPopupNew();	
				Table objTable1=null;
				int rowcount=0;
				List<WebElement> tableElement = web.findElements(By.tagName("table"));
				if(sectionReport.equals("File Info")){
					List<WebElement>list= new ArrayList<WebElement>();
					 objTable1 = new Table(tableElement.get(0));
					
			        rowcount=objTable1.getRowCount();
			        for(int i=0;i<rowcount;i++){
			        	if(i==0){
			        		innMap.put("File Name:", objTable1.getTextOfCell(0,0));
			        	}
			        
			        	else{
			             innMap.put(objTable1.getTextOfCell(i,0), objTable1.getTextOfCell(i,1));  
			             innMap.put(objTable1.getTextOfCell(i,2), objTable1.getTextOfCell(i,3));  
			        	}
			        }
			        	
			        
			        map.put("File Info", innMap);
			        WebUtility.accessWebUtility().selectPopupFormButton(web, "closeButtonNode");
					return map;
					
					
				}
				else if(sectionReport.equals("Task Information")){
					
					innMap.clear();
					map.clear();
					 objTable1 = new Table(tableElement.get(2));
				        innMap.clear();
				        rowcount=0;
				        rowcount=objTable1.getRowCount();
				        for(int i=1;i<rowcount;i++){
				        	innMap.put(objTable1.getTextOfCell(i,0), objTable1.getTextOfCell(i,1));
				        }
				        map.put("Task Information", innMap);
				        WebUtility.accessWebUtility().selectPopupFormButton(web, "closeButtonNode");
				        return map;
				}
			return map;
			
			}
			
			/**
			 * This is the Internal method
			 */
			public void getReportPreviewClick(String streamName){
				this.objBrowser.objTLM.addReport("ALB [MonitorTask::getReportPreviewInfo] : This API returns the Report Preview of the Schedule File", 1);
					for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
				         if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("search")){
				        	 TLM.accessTLM().addReport(	" [ REPORT | Search ] Click on Search Item for  ",1, "EQ", 
				        			 WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
								break;
				         }
					}
					String index = null;
					int fileName=-1;
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
						Table objTable = new Table(elemObj);
						fileName=objTable.getColIdxOfHeader("File");
						if (fileName> 0 )
							break;
					}
					/** Mouse hover on testplan name : To resolve a issue. **/
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
					Table objTable = new Table(elemObj);
					if(objTable.getCellInstance(0,fileName).getText().trim().equals(streamName)){
						Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
						actions.moveToElement(objTable.getCellInstance(0,fileName+1)).build().perform();
						index = objTable.getCellInstance(0,fileName-1).getText();
						break;
						}
					}
					/** Mouse hover on report icon name **/
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("span",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
						if(elemObj.getAttribute("class") != null && elemObj.getAttribute("class").equals("serialNumber index") 
								&& elemObj.getText().equals(index)){
							Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
							actions.moveToElement(elemObj).click().build().perform();
							TLM.accessTLM().addReport(" [ REPORT | ReportPreview ] Mouse Over on Report Preview..... ",1);
							break;
						}
					}
					/** Click on report icon name **/
//					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("img",
//							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
//						if(elemObj.getAttribute("src") != null && elemObj.getAttribute("src").contains("reportpreview_hover.png")){
//							System.out.println(elemObj.getAttribute("src"));
//						}
//						if(elemObj.getAttribute("src") != null && elemObj.getAttribute("src").contains("reportpreview_hover.png")){
//							TLM.accessTLM().addReport(" [ REPORT | ReportPreview ] Click on Report Preview.",1,"EQ",
//									WebUtility.accessWebUtility().clickElement(elemObj)==1 ? 1 :0,1);
//							break;
//						}
//					}
					
//						WebUtility.accessWebUtility().SelectElement_MouseOver(objTable.getCellInstance(0,fileName-1));
//					if(streamName.contains(objTable.getCellInstance(0,fileName).getText().trim())){ 
//						if(streamName.contains(objTable.getCellInstance(0,fileName).getText().trim())){
//						List<WebElement> list= new ArrayList<WebElement>();
//						list=ElementParser.accessParser().getListOfElements("img", objTable.getCellInstance(0, (fileName-1)));
//						for(WebElement e:list){
//						    if(null!=e.getAttribute("src") && e.getAttribute("src").contains("/@@/batonimage/new_image/reportPreview.png")){
//						    	 if(null!=e.getAttribute("src") && e.getAttribute("src").contains("reportPreview.png")){
//						    		 WebUtility.accessWebUtility().SelectElement_MouseOver(e);
//						    		 TLM.accessTLM().addReport(" [ REPORT | ReportPreview ]Click on Report Preview..... ",1);
//						    	 return;
//						    }
						
//						}
			}
			
			
/**
 * ##########################################################################################################################################
 * This APi is used to get the Report Preview Information(It is a case of Method Overloading). when user only need File Structure at that time this method is 
 * called
 * 
 * ###########################################################################################################################################
 */
			
			public TreeMap<String, Multimap<String, TreeMap<String,String>>>  getReportPreviewInfo(String streamName){
		
				/**
				 *
				 * @Return: 
				 *   This Method return a map containing all value corresponding to the File Structure
				 * 
				 * @Parameter:String streamName: The File Name for which user wants to get Report Preview
 				 * 
 				 * @Usage:
 				 *      MonitorTask.accessMonitorTask().getReportPreviewInfo("Main Hoon Don.mp3", ;
				 */
				
				TreeMap<String, Multimap<String, TreeMap<String,String>>> map1= new TreeMap<String, Multimap<String, TreeMap<String,String>>>();
				this.getReportPreviewClick(streamName);
				WebElement web=SuiteUtility.accessSuiteUtility().getBatonPopup();	
				Table objTable1=null;
 				int rowcount=0;
				List<WebElement> tableElement = web.findElements(By.tagName("table"));
				
				Multimap<String, TreeMap<String,String>> multimap = ArrayListMultimap.create();
				objTable1 = new Table(tableElement.get(1));
		        rowcount=0;
		        rowcount=objTable1.getRowCount();
		        for(int i=1;i<rowcount;i++){
		        	TreeMap<String,String> innermapi= new TreeMap<String,String>();	
		        	try{
		        		int col=objTable1.getColCountOfRow(i);
		        		if(col>1){
		                	innermapi.put("Track ID", objTable1.getTextOfCell(i,1));
		                	innermapi.put("Errors", objTable1.getTextOfCell(i,2));
		                	innermapi.put("Warnings", objTable1.getTextOfCell(i,3));
		        		}
		        }catch (Exception e) {
					// TODO: handle exception
				}
		        	
		        	multimap.put(objTable1.getTextOfCell(i,0), innermapi);
		        }
		        
		        map1.put("File Structure", multimap);
		        WebUtility.accessWebUtility().selectPopupFormButton(web, "closeButtonNode");
				return map1;				
			
			}
			
			
	
			/**
			 * This Method is used to Click on Corresponding Radio Button of Test Plan
			 * Usage : Inside another method of class 
			 */
			
			
			public void clickonCheckedButtonTestPlan(WebElement wbObj , String value){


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
			
			public void AddRemoveColumns(TreeMap<String, ArrayList<String>> data , String Button) {
				/************************************************************
				* This API is use to Add Remove Columns from monitor Screen.
				* 
					TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
					ArrayList<String> ColumnsToAdd = new ArrayList<String>();
					ColumnsToAdd.add("Started at");
					ColumnsToAdd.add("Time to complete");
					
					AddRemove.put("ADD", ColumnsToAdd);
					ArrayList<String> ColumnsToRemove = new ArrayList<String>();
					ColumnsToRemove.add("File");
					AddRemove.put("Remove", ColumnsToRemove);
					
				*	Usage1 :Accounts.accessAccounts().AddRemoveColumns(AddRemove, "apply");
					*If you are giving restore default button than we have to pass an empty map
				*	Usage2 :Accounts.accessAccounts().AddRemoveColumns(AddRemove, "restoreDefaults");
				************************************************************/
				
				ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wbc = ConfigureColumnButton.getElementObj();
				System.out.println(SuiteUtility.accessSuiteUtility().getValue("Configure Columns"));
				for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
					if(e.getAttribute("title").contains(SuiteUtility.accessSuiteUtility().getValue("Configure Columns"))){
						
						TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Clicked on configure button", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
					
				}
				Browser.getBrowserInstance().delay(2);
				WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
				
			if (data != null) {
				if (data.keySet().contains("ADD")) {
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("Available_Column");
					WebElement elementobject = elementparser.getElementObj();
					List<WebElement> elem = ElementParser.accessParser().getListOfElements("p", elementobject);
					Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
					// control down
					for (WebElement ele : elem) {
						ArrayList<String> columnName = data.get("ADD");
					    for(String name:columnName) {
					    	System.out.println(SuiteUtility.accessSuiteUtility().getValue(name));
						if (SuiteUtility.accessSuiteUtility().getValue(name).contains(ele.getText())) {
							TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Selecting Columns to Move", 1, "EQ",1, 1);
							action.keyDown(Keys.CONTROL).click(ele).keyUp(Keys.CONTROL).perform();
						}
					    }
					}
					// click on arrow icon
					for (WebElement e : ElementParser.accessParser().getListOfElements("div", popupelem)) {
						if (e.getAttribute("class").contains("task_right_move")) {

							TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Clicked on next Arrow", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							break;
						}
					}
				}
				if (data.keySet().contains("Remove")) {
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("Current_Column");
					WebElement elementobject = elementparser.getElementObj();
					List<WebElement> elem = ElementParser.accessParser().getListOfElements("p", elementobject);
					Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
					// control down
					for (WebElement ele : elem) {
						if (data.get("Remove").contains(ele.getText())) {
							action.keyDown(Keys.CONTROL).click(ele).keyUp(Keys.CONTROL).perform();
						}
					}
					// click on arrow icon
					for (WebElement e : ElementParser.accessParser().getListOfElements("div", popupelem)) {
//						if (e.getAttribute("src").contains("prev_orange.png")) {
						if (e.getAttribute("class").contains("task_left_move")) {

							TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Clicked on previous Arrow", 1,
									"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							break;
						}

					}

				}
			}
				WebUtility.accessWebUtility().selectPopupFormButton(popupelem, Button);
			

			}
			
			/********************************************************************************
			 * This API is used restore the defalt columns.
			 *
			 ********************************************************************************/
			public void restoreDefaults(){
				
				ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wbc = ConfigureColumnButton.getElementObj();
				for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
					if(e.getAttribute("title").contains(SuiteUtility.accessSuiteUtility().getValue("Configure Columns"))){
						TLM.accessTLM().addReport(" Clicked on configure button", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
				}
				Browser.getBrowserInstance().delay(2);
				
				SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Restore Defaults");
				
//				WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
//				WebUtility.accessWebUtility().selectPopupFormButton(popupelem, "restoreDefaults");
				
			}
			
			public void deleteTask(String[] deleteProfiletask, int tab){
				/******************************************************************
				* This API is used to delete  Task 
				* @Parameters:
				*     Array of String containing list of task that are to be deleted 
				*     int tab= 1 or 0 
				*********************************************************************/
				this.objBrowser.objTLM.addReport(" [ ALB | MonitorTask ] : Delete the Profiled task.",tab);
				MonitorTask.accessMonitorTask().gotoSelectedTaskPages(SuiteUtility.accessSuiteUtility().getValue("All Tasks"));
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
				
				Browser.getBrowserInstance().delay(3);
				for (WebElement element:ElementParser.accessParser().getListOfElements(
						"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
					if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
						element.click();
						this.objBrowser.objTLM.addReport("Click on Right Side Drop Down button in header Section", 1);   
					}
				}
				
				Browser.getBrowserInstance().delay(10);
				ElementParser elementparser= ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
				WebElement wb= elementparser.getElementObj();
				for(String element:deleteProfiletask){
					WebUtility.accessWebUtility().editFormElementForLabel(wb, element, "CheckBox", "ON", "Backward");
					}
				elementparser= ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				wb= elementparser.getElementObj();
				//Clicking on Generate Test Plan button
				WebUtility.accessWebUtility().selectPopupFormButton(wb, SuiteUtility.accessSuiteUtility().getValue("Delete"));
				//Added Pop up Message
				WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
				TLM.accessTLM().addReport(" Click on OK Button successfully... ", 1, "EQ",
						WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
				}
			
			
			
			public HashMap<String , HashMap<String,String>> getSummarizeResult(){
				/******************************************************************
				* This API is used to get Summarize Result. 
				* Example : 
				*********************************************************************/
				this.objBrowser.objTLM.addReport(" [ ALB | MonitorTask ] : to get Summarize Result.",1);
				HashMap<String , HashMap<String,String>> data = new HashMap<String , HashMap<String,String>>();
				HashMap<String,String> innerdata1 = new HashMap<String,String>();
				HashMap<String,String> innerdata2 = new HashMap<String,String>();
				HashMap<String,String> innerdata3 = new HashMap<String,String>();
				MonitorTask.accessMonitorTask().gotoSelectedTaskPages(SuiteUtility.accessSuiteUtility().getValue("All Tasks"));
//				MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");
				Browser.getBrowserInstance().delay(3);
				for (WebElement element:ElementParser.accessParser().getListOfElements(
						"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
					if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
						element.click();
						this.objBrowser.objTLM.addReport("Click on Right Side Drop Down button in header Section", 1);
						}
					}
				Browser.getBrowserInstance().delay(3);
				/****** Click Done on Summarize Result button. ************/
				ElementParser elementparser= ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
				WebElement wb = elementparser.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
					if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Summarize Result")) && elem.isDisplayed()){
						TLM.accessTLM().addReport("[REPORT | Testcase] : Click doen on Summarize Result",1,"EQ",
								WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
						}
					}
				System.out.println("");
				/****** Click done on Show Auto QC results checkbox. ************/
//				ElementParser PopUpParser2 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
				WebElement wb4 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input",wb4)){
					if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("checkbox")){
						TLM.accessTLM().addReport("[REPORT | Testcase] : Click done on Show Auto QC results.",1,"EQ",
								WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
						}
					}
				System.out.println("");
				/****** Get data of Summarize Result in hashMap form.  ************/
				ElementParser PopUpParser3 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
				WebElement wb3 = PopUpParser3.getElementObj();
				int i = 0;
				for (WebElement element : ElementParser.accessParser().getListOfElements("table",wb3)){
					i+=1;
					for (WebElement elem : ElementParser.accessParser().getListOfElements("tr",element)){
						if(elem.getText() != null && !elem.getText().equals("")){
							if(i==1){
								innerdata1.put(elem.getText().split("\n")[0], elem.getText().split("\n")[1]);
								}else if (i==2){
									innerdata2.put(elem.getText().split("\n")[0], elem.getText().split("\n")[1]);
									}else if(i==3){
										innerdata3.put(elem.getText().split("\n")[0], elem.getText().split("\n")[1]);
										}
							}
						}
					}
				data.put("Task Status Summary",innerdata1);
				data.put("Result Summary",innerdata2);
				data.put("Auto QC Result Summary",innerdata3);
				
				
				/****** Click Done on OK button. ************/
				ElementParser PopUpParser4 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
				WebElement wb5 = PopUpParser4.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input",wb5)){
					if(elem.getAttribute("type") != null && elem.getAttribute("type").equals("button")){
						TLM.accessTLM().addReport("[REPORT | Testcase] : Click done on OK button.",1,"EQ",
								WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
						}
					}
				
				return data;
				
				}

			public void CancelAllTaskinQueue() {
				AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
				Object object = null ;
				Vector param = new Vector();
				int flag =1;
				try{
					object = AdminBaton.execute("Tasks.cancelAllTasksInQueue", new Vector());
				}
					catch(Exception e){
						flag++;
						e.printStackTrace();
						}
				
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : All task have been cancelled",1,"EQ", flag, 1);
			}

			public void AbortAllTaskInProgress() {
				AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
				Object object = null ;
				Vector param = new Vector();
				int flag =1;
				try{
					object = AdminBaton.execute("Tasks.abortAllTasksInProgress", new Vector());
					
					}catch(Exception e){
						flag++;
						e.printStackTrace();
						}
				
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :All task have been aborted",1,"EQ", flag, 1);
				
			}
			/******************************************************************
			* This API is used to open Dropdown on Search Page for various options. 
			* @Parameters:
			*     label : For which parameter dropdown needs to be opened. 
			*     n : if n==1 , it opens up the very next dropdown from the label and so on.
			*     @Usage : expandComboBoxAfterText("Content Location", 1)
			*********************************************************************/
			public int expandComboBoxAfterText(String label, int n)
			{
//				String xpath = "//*[normalize-space(text())=\""+SuiteUtility.accessSuiteUtility().getValue(label)+"\"]//following::*[text()='ÃÂ¢ÃÂÃÂ¼']["+n+"]/..";
//				String xpath = "//*[normalize-space(text())=\""+SuiteUtility.accessSuiteUtility().getValue(label)+"\"]//following::*[text()='Ã¢ÂÂ¼']["+n+"]/..";
				String xpath = "//*[normalize-space(text())=\""+SuiteUtility.accessSuiteUtility().getValue(label)+"\"]//following::*[text()='▼']["+n+"]/..";
				for(WebElement we : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)))
				{
					if(we.isDisplayed())
						return WebUtilityNew.accessWebUtilityNew().clickElement(we);
				}
				return 0;
			}
			/******************************************************************
			* This API is select TestPlan version on Search Page Popup. 
			* @Parameters:
			*     label : For which parameter dropdown needs to be opened. 
			*     n : if n==1 , it opens up the very next dropdown from the label and so on.
			*     @Usage : expandComboBoxAfterText("Content Location", 1)
			*********************************************************************/
			public int selectVersionForTestPlan(String testPlanName, String version)
			{
				String xpath = "//*[normalize-space(text())='"+testPlanName+"']//following::td[text()='"+version+"']";
				for(WebElement we : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)))
				{
					if(we.isDisplayed())
						return WebUtilityNew.accessWebUtilityNew().clickElement(we);
				}
				return 0;
			}
			/******************************************************************
			* This API is select Data under the Header name of Task Tab under Monitor Health Page. 
			* @Parameters: 
			*     headerName : if headerName==Finished Tasks , it returns the count of Finished Task as shown under Task Tab of Monitor Health Page.
			*     @Usage : selectDataUnderHealthTaskTab("Finished Tasks")
			*     @Usage : selectDataUnderHealthTaskTab("Aborted Tasks")
			*********************************************************************/
			public String selectDataUnderHealthTaskTab(String headerName)
			{
				String xpath = "//div[@data-dojo-attach-point='taskTab']//div[@class='summaryDashlet']//following::div[@class='headerDiv' and contains(text(), '"+headerName+"')]//following::div[@class='dataDiv'][1]";
				for(WebElement we : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)))
				{
					if(we.isDisplayed())
						return we.getText().trim();
				}
				return null;
			}
			
			/*No Change required for MLS - varun*/
			/******************************************************************
			* This API is use to get data of Actions Details by hovering at corresponding file 
			* @Parameters:  File Name
			* @Usage : MonitorTask.accessMonitorTask().getActionDetailData("10 minutes.mxf");
			* @return : Map of Action Details like (Action, Details, Status, Progress)
			*********************************************************************/
			public HashMap<Integer, ArrayList<String>> getActionDetailData(String FileName) {
				Browser.getBrowserInstance().delay(10);
				//String Xpath = "//a[text()='"+FileName+"']//following::img[contains(@src,'actionsDetails.png')][1]";
				String Xpath = "//td[contains(@class,'showActionsDetails')]";
				WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath)));
				HashMap<Integer, ArrayList<String>> map = new HashMap<Integer, ArrayList<String>>();
				int i = 1;
				WebElement tab = CommonUtility.getDisplayedElement("ACTION_DETAILS");
				List<WebElement> List = ElementParser.accessParser().getListOfElements("tr", tab);
				for (WebElement elem : List) {
					ArrayList<String> Al =  new ArrayList<String>();
					List<WebElement> List1 = ElementParser.accessParser().getListOfChildElements(elem);
					for (WebElement elem1 : List1) {
						if(elem1!=null && elem1.getTagName().equals("td") && elem1.isDisplayed() && !elem1.getText().isEmpty()) {
							Al.add(elem1.getText());
						}
					}
					if(!Al.isEmpty()) {
						map.put(i, Al);
						i++;
					}
				}
				return map;
			}	
			
			public void moveFieldToAvailableColumns(String colname)
			{
				//open popup
				MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
				//click on item button to move
				for(WebElement el : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//li[@value='"+SuiteUtility.accessSuiteUtility().getValue(colname)+"']")))
				{
					if(el.isDisplayed())
					{	WebUtilityNew.accessWebUtilityNew().clickElement(el);
						break;
					}
				}

				WebUtilityNew.accessWebUtilityNew().clickElement(MonitorTaskOR.getDisplayedElement("MOVETOAVAILABLECOLS_BUTTON"));
				
				if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
					return;

				SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp(SuiteUtility.accessSuiteUtility().getValue("apply"));
				Browser.getBrowserInstance().delay(5);
			}
			
			public void moveFieldUpInOrder(String colname, int pos)
			{
				//open popup
				//WebUtilityNew.accessWebUtilityNew().clickElement(MonitorTaskOR.getElement("CONFIG_ICON"));
				MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
			//	System.out.println("hehehe");
				//click on item button to move
				for(WebElement el : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//p[normalize-space(text())=\""+SuiteUtility.accessSuiteUtility().getValue(colname)+"\"]")))
				{
					if(el.isDisplayed())
					{	WebUtilityNew.accessWebUtilityNew().clickElement(el);
						break;
					}
				}

				for(int ctr =0; ctr<pos; ctr++)
				{	
//					for(WebElement el : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//p[normalize-space(text())=\""+SuiteUtility.accessSuiteUtility().getValue(colname)+"\"]//following::img[contains(@src,'move-top.png')]")))
					for(WebElement el : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//p[normalize-space(text())=\""+SuiteUtility.accessSuiteUtility().getValue(colname)+"\"]//following::img[contains(@class,'actionsables task_icon_move_top')]")))	
					{
						System.out.println(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//p[normalize-space(text())=\""+SuiteUtility.accessSuiteUtility().getValue(colname)+"\"]//following::img[contains(@class,'actionsables task_icon_move_top')]")).size());
						System.out.println(el.isDisplayed());
						if(el.isDisplayed())
						{	
							WebUtilityNew.accessWebUtilityNew().clickElement(el);
							break;
						}
					}
				}
				
				if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
					return;

				Browser.getBrowserInstance().delay(0.5);
				SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp(SuiteUtility.accessSuiteUtility().getValue("apply"));
			}
			/****
			 * 
			 * @param task name of task10minutes.mxf
			 * @param action report type to be exported Eg. JSPN Report 
			 */
			public void clickOnMoreOptionsActionForTask(String task, String action)
			{	try{
//				String xp = "//span[text()='"+task+"']/following::img[contains(@src,'dots-three-vertical.png')]";
//				WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp)));
//			//hower over another element to make the tooltip dissapear
//				WebUtility.accessWebUtility().SelectElement_MouseOver(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='"+action+"']")));
//				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(action);
				/***Click on option to download Json Report**/
				
				
				for(WebElement elm : ElementParser.accessParser().getListOfElements("img", 
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
					if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("task_three_vertical_dots")){
						TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on the dots", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
						Browser.getBrowserInstance().delay(3);
						break;
					}
				}
				System.out.println(action);
				if(action == "xmlimg") {
					// Browser.getBrowserInstance().getDriverInstance().
						//	findElement(By.xpath("//span[@class='xmlimg']")).click();
//					if(clickXML.isDisplayed()) {
//						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on given Report option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(clickXML), 1);
//						Browser.getBrowserInstance().delay(3);
//						
					 
//					}
					
					for(WebElement elm : ElementParser.accessParser().getListOfElements("span", 
							 ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
						if(elm.getAttribute("class").contains(action)){
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on given Report option - XML. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
							Browser.getBrowserInstance().delay(3);
							break;
						}
					}
				}
				else if(action == "BVR Report") {
					
//					Actions action1  = new Actions(Browser.getBrowserInstance().getDriverInstance());
//					WebElement report = SuiteUtility.accessSuiteUtility().getSpanElement("JSON Report");
//					action1.moveToElement(report);
//					
//					action1  = new Actions(Browser.getBrowserInstance().getDriverInstance());
//					report = SuiteUtility.accessSuiteUtility().getSpanElement(action);
//					action1.moveToElement(report);
//										
//										
//					WebUtility.accessWebUtility().clickElement(report);
					 Actions action1 = new Actions(Browser.getBrowserInstance().getDriverInstance());

					    // Find the report element you want to hover over
					    WebElement reportToHover = SuiteUtility.accessSuiteUtility().getSpanElement("JSON Report");

					    // Perform the mouse hover action
					    action1.moveToElement(reportToHover).perform(); // Use .perform() to execute the action

					    // Add a delay to ensure the tooltip is displayed before clicking
					    Browser.getBrowserInstance().delay(1); // Adjust delay as necessary

					    // Now find the BVR Report element and click it
					    WebElement bvrReport = SuiteUtility.accessSuiteUtility().getSpanElement(action);

					    // Move to the BVR Report element and click it
					    action1.moveToElement(bvrReport).click().perform(); // Hover and click in one action

				}
				else {			
					
//					for(WebElement elm : ElementParser.accessParser().getListOfElements("span", 
//							 ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
//						if(elm.getAttribute("class").contains(action)){
//							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on given Report option - XML. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
//							Browser.getBrowserInstance().delay(3);
//							break;
//						}
//					}
				
//					for(WebElement elm : ElementParser.accessParser().getListOfElements("img", 
//							 ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
//						if(elm.getText().contains(action)){
//							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on given Report option. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
//							Browser.getBrowserInstance().delay(3);
//							break;
//						}}
					
					
					
					
					SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(action);
					
				}
				
			}catch(Exception e){
				System.out.println("Exception occured while clicking action ."+ action + e.getMessage());
			}
			}
				
			/******************************************************************
			 * This API is use to get Profiled task 
			 * @Parameters:  File Name
			 * @Usage : MonitorTask.accessMonitorTask().getprofiledTask("10 minutes.mxf");
			 * @return : 1 if file is profiled 0: if not 
			 *********************************************************************/
			public int getprofiledTask(String task) {
				int flag = 0;
				String Xpath = "//a[text()='"+task+"']";
				WebElement  ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				if(ele.isDisplayed()) {
					flag = 1;
				}
				return flag;
			}

			/******************************************************************
			 * This API is use to get Profiled task 
			 * @Parameters:  File Name
			 * @Usage : MonitorTask.accessMonitorTask().getScheduledTask("10 minutes.mxf");
			 * @return : 1 if file is Scheduled 0: if not 
			 *********************************************************************/
			public int getScheduledTask(String task) {
				int flag = 0;
				String Xpath = "//a[text()='"+task+"']";
				WebElement  ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				if(ele.isDisplayed()) {
					flag = 1;
				}
				return flag;
			}
			
			/********************************
			 * This method has not been used any where in the code, sofornownot changing it for Multi Language Support - Varun
			 * 
			 */
			public void checkCategorizedSearchOption(String selectOtionName , String category) {
				String Xpath = "//select[@data-dojo-attach-point='"+selectOtionName+"']/"
						+ "optgroup[@label='"+category+"']";
				WebElement  ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				if(ele.isDisplayed()) {
					TLM.accessTLM().addReport("[ SEARCH | TestCase ] : Category found in Search Option ", 1, "EQ", 1, 1);
				}
				else {
					TLM.accessTLM().addReport("[ SEARCH | TestCase ] : Category found in Search Option ", 1, "EQ", 0, 1);
						
				}
				
			}
			
			/***
			 * This function is used for add/remove column Monitor PAge
			 * @param column : column name(text) which need to add/remove
			 * @param Action : 1 for Add and 0 for Remove
			 * @return
			 */
			public int AddRemoveColumnUsingXpath(String column , int Action) {				
				MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
				WebUtility.accessWebUtility().delayForPageLoad();
				List<WebElement> listOfUser = null;
				String xPath = "//ul[@data-dojo-attach-point='gridSettingsLeftUL']//p";
				String xPath1 = "//ul[@data-dojo-attach-point='gridSettingsRightUL']//p";
				if(Action == 1) {
					listOfUser = Browser.getBrowserInstance().getDriverInstance().findElements
				(By.xpath(xPath));
				}
				else if (Action == 0) {
					listOfUser = Browser.getBrowserInstance().getDriverInstance().findElements
							(By.xpath(xPath1));
				}
				int Userflg = 0;
				
				for (WebElement user : listOfUser) {
					if(user.getText().contains(SuiteUtility.accessSuiteUtility().getValue("\""+column+"\"").replace("\"", "")) ){
						user.click();
						WebElement e = null;
						if(Action == 1) {
							// Black Theme CHange
							//e = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//img[contains(@src,'next_orange.png')]"));
							e = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='rightClickIcon']//div"));
									
						}
						else if(Action == 0) {
							//e = Browser.getBrowserInstance().getDriverInstance().
								//	findElement(By.xpath("//img[contains(@src,'prev_orange.png')]"));
							e = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='leftClickIcon']//div"));
						}
						if(e.isDisplayed()) {
							e.click();
							Browser.getBrowserInstance().delay(8);
							SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue(SuiteUtility.accessSuiteUtility().getValue("Apply"));
							Userflg++;
							break;
						}
					}			
				}
				return Userflg;
			}
			
			/***
			 * This function is used for check column text available in Monitor Page 
			 *  @param class  : contains class variable 
			 * Author:Garima
			 */
			public WebElement getMonitorColumn(String className) {
				String xPath = "//td[contains(@class,'"+className+"')]/div";
				WebElement textExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
				if(textExist.isDisplayed() ) {				
					TLM.accessTLM().addReport("[Testcase |  Report] : Column Field Available", 1, "EQ", 1, 1);	
					return textExist;
				}
				else {
					
					TLM.accessTLM().addReport("[Testcase |  Report] : Column Field Available", 1, "EQ", 0, 1);			
					return null;
				}
			}
			
			public void saveSearch(String value){
				String xpath = "//span[@data-dojo-attach-point='searchsaveicon']";
				int clickonsave = WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				String xp = "//input[@data-dojo-attach-point='textbox,focusNode']";
				WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp));
				elem.click();
				elem.clear();
				elem.sendKeys(value);
				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save Search");
				SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");
				SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");
			}

			public ArrayList<String> getExpectedTask_UsingAPI_For_SF() {
				this.objBrowser.objTLM.addReport("ALB [Task::getAllTaskWithIncreasedTimeLimit] : "
						+ "This API is used to getAllTaskWithIncreasedTimeLimit.", 1);
				
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				
				Vector<String> list = new Vector<String>();
				ArrayList<String> names = new ArrayList<String>();
				Map<String, String > info = null;
				/**********************************************/
				AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
				int limitWaitTime = 0;
				String[] ids = null;
				while (limitWaitTime < 20) {

					try {
						list = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
						// System.out.println(a.getClass());
						ids = list.toArray(new String[list.size()]);
						if (ids.length > 0) {
							break;
						} else {
							WebUtility.accessWebUtility().refreshBrowser();
							Browser.getBrowserInstance().delay(10);
							limitWaitTime += 1;
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}

				Object taskInfo = null;
				Vector TaskID = new Vector();
				for (String id : ids) {
					TaskID.addElement(id);
					try {
						taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
						info = (Map<String, String>)taskInfo;
						names.add(info.get("fileDisplayName"));
						TaskID.clear();
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				}
			return names;
			}
									
}
