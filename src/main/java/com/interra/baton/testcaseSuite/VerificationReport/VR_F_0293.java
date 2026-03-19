package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0293 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that  when Info is Reported, user will not "
				+ "be able to perform Ignore/ Restore the Info Reported.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0293");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0293 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0293.",1);
		 /** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Global Test Plan With all check enable");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath()
				 + "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258/black.mpg");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("black.mpg");
		 Browser.getBrowserInstance().delay(2);
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 Browser.getBrowserInstance().delay(2);
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 HashMap<String,String> data1 = new HashMap<String,String>();
		 data1.put("synopsis", "Stream is analyzed with PSE Video Flash");
		 data1.put("nodename", "MPEG2 Video (ID=224)");
		 data1.put("ignore", "yes");
		 data1.put("comment", "New Comment");
		 int FinalResult = 1;
		 /****************************************************************************************/
		 VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 /** Click on Error tab. **/
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 /** Click on Expand  Button. **/
		 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			 if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")&& wb.isDisplayed()){
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.",1,"EQ",
						 WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				 break;
				 }
			 }
		 try{
			 ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			 WebElement op = elementparserop.getElementObj();
			 /** Select option 200.  **/
			 for(WebElement option : ElementParser.accessParser().getListOfElements("option", op)){
				 if(option.getText().equals("200")){
					 WebUtility.accessWebUtility().clickElement(option);
					 }
				 }
			 } catch(Exception e){
				 }
		 /** Get Error data. **/
		 ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		 WebElement wb = elementparser.getElementObj();
		 
		 outter : for(WebElement key : ElementParser.accessParser().getListOfChildElements(wb)){
			 if(null != key.getAttribute("trackname") && key.getAttribute("trackname").equals(data1.get("nodename"))){
				 System.out.println(key.getAttribute("trackname"));
				 TreeMap<String,Integer> format = new TreeMap<String,Integer>();
				 int exit = 0;
				 int flag = 0;
				 do{
					 WebElement newkey = key;
					 for(WebElement level1 : ElementParser.accessParser().getListOfDescendantElements(newkey)){
						 if(null != level1.getAttribute("role") && level1.getAttribute("role").equals("region")){
							 int Hash = -1;
							 for(WebElement tab : ElementParser.accessParser().getListOfElements("table", level1)){
								 if(Hash == -1){
									 int i = 0 ;
										for(WebElement th : ElementParser.accessParser().getListOfElements("th", tab)){
											if(th.isDisplayed()){
											if(th.getAttribute("class").contains("synopsis")){
													format.put("synopsis", i);
													break;
											}
											i += 1;
										}
										}
										System.out.println(format);
										Hash = 1;
										} else{
											Table objTable = new Table(tab);
											if(objTable.getColCountOfRow(0) > 4){
												if(format.containsKey("synopsis")){
													if(objTable.getCellInstance(0, format.get("synopsis").intValue()).getText().equals(SuiteUtility.accessSuiteUtility().getValue("\""+data1.get("synopsis")+"\"").replace("\"", ""))){
														WebUtility.accessWebUtility().clickElement(objTable.getCellInstance(0, format.get("synopsis").intValue()));
														flag = 1;
														break outter ;
														}
													}
												}
											}
									}
								}
							}
						/** Check for new page. **/
						for(WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)){
							if(null != newpage.getAttribute("class") && newpage.getAttribute("class").equals("dgrid-next")){
								if(null != newpage.getAttribute("tabindex") && newpage.getAttribute("tabindex").equals("0")){
									WebUtility.accessWebUtility().clickElement(newpage);
									break;
									}else{
										exit = 1;
										break;
										}
								}
							}
						}while(exit == 0 && flag == 0);
					if(flag == 0){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : synopsis is not found...",1,"EQ",0, 1);
						return;
						}
					}
				}
		 try{
				if(data1.get("ignore").equals("yes")){
					WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
					for(WebElement elem : ElementParser.accessParser().getListOfElements("a", pop)){
						if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("formButton") 
								&& elem.getText().equals("Ignore")){
							FinalResult = 0;
							break;
							}
						}
					}
				}catch(Exception e){
					
				}
			/** Close Popup. **/
		 SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
//			ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
//	    	WebElement popup  = PopUpParse.getElementObj();	    	
//	    	/** Click on Submit button. */
//	    	for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", popup)){
//	    		try{
//	    			if(null != Elem.getAttribute("title") && Elem.getAttribute("title").equals("Cancel")){
//	    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Close Button sucessfully",1,"EQ",
//	    						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
//	    				break;
//	    				}
//	    			}catch(Exception e){}
//	    		}
			VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info is Reported, user will not "
				+ "be able to perform Ignore/ Restore the Info Reported.s" ,1,"EQ",FinalResult, 1);
		 /****************************************************************************************/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0293.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
