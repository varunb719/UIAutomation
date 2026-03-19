package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0167 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the changes done in the report by a user are available on re-opening the VR if user has closed it first time without finish review.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0167");
		attributeMap.put("SVN_REVISION","73889");	
	}
	public VR_F_0167 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0167",	1);
		
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		
		
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		
		Browser.getBrowserInstance().delay(10);				
		
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		/**  Add Comment on particular synopsis. **/
		HashMap<String ,String> data = new HashMap<String ,String>();
		data.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Add comment", "VR_F_0167_Error_Comment");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/**  Ignoring a particular synopsis. **/
		data.clear();
		data.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Ignore this error", null);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing of VR before Finishing review!!!.",1);
		
		/**  Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VR closed succussfuly!!!.",1);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VR to be launched again!!!.",1);
		/**  Open VR again for verification of comment. **/
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		/**  Verify Finish Review option is still available instead of Start Review. **/
		int finish_flag = 0;
    	WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
    		if(elem.getText().equals("Finish Review")){
    			finish_flag++;
    			break;
    		}
    	}
		
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Finish Review option is still been enabled on re-launching VR!!!.",1,"EQ", finish_flag,1);
    	
    	/**  Verify for comment entered before closing VR window previously. **/
    	data.clear();
    	data.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		data.put("synopsis", "The chroma format of the video does not match the specified criteria.");
    	VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Comment is appearing as entered..." ,1,"EQ",this.verificationComment(data), 2);
    	
    	/**  Verify for synopsis ignored still persists. **/
    	Browser.getBrowserInstance().delay(5);
		WebElement wb1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj();
		int error_strike = 0;
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("table",wb1)){
			if(elem1.getAttribute("class").equals("dgrid-row-table dgrid-row-ignored"))
			{
				error_strike=1;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | VR ] : Errors has been ignored successfully ....... ",1,"EQ", error_strike, 1);
		
		
		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
    	
		Browser.getBrowserInstance().delay(10);
		
		/** Validate through audit trail. **/
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "Error Comments");
		System.out.println(validate1);
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			if(validate1.get("1").get("Comment").equals("Comment added on 1 error(s) by Anonymous")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : error comments are "
						+ "available in error description tab in Audit Trials.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : error comments are "
						+ "available in error description tab in Audit Trials.",1,"EQ",0, 1);
			}
			
		}else{
			if(validate1.get("1").get("Comment").equals("Comment added on 1 error(s) by Administrator")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : error comments are "
						+ "available in error description tab in Audit Trials.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : error comments are "
						+ "available in error description tab in Audit Trials.",1,"EQ",0, 1);
			}
			
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0167",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

     }
	  
	  private int verificationComment(HashMap<String ,String> data)
		{
			int comment_text = 0;
			VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
			/** Click on Expand  Button. **/  
			for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
				if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")&& wb.isDisplayed()){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.",1,"EQ",
							WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
					break;
				}
			}

			ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			WebElement op = elementparserop.getElementObj();
			/** Select option 200.  **/
			for(WebElement option : ElementParser.accessParser().getListOfElements("option", op)){
				if(option.getText().equals("200")){
					WebUtility.accessWebUtility().clickElement(option);
				}
			}

			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			WebElement wb = elementparser.getElementObj();
			outer : 
				for(WebElement key : ElementParser.accessParser().getListOfChildElements(wb)){
					if(null != key.getAttribute("trackname") && key.getAttribute("trackname").equals(data.get("nodename"))){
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
													if(objTable.getCellInstance(0, format.get("synopsis").intValue()).getText().equals(data.get("synopsis"))){
														WebElement parent = ElementParser.accessParser().getParentElement(objTable.getCellInstance(0, format.get("synopsis").intValue()));
														for(WebElement option : ElementParser.accessParser().getListOfElements("div", parent))
														{
															System.out.println("some = "+option.getText());
															if(option.getText().equals("Comments:"))
															{
																comment_text = 1;
															}
															if(option.getText().equals("# VR_F_0167_Error_Comment"))
															{
																comment_text = 2;
															}
															
														}
														flag = 1;
														break outer ;
													}
												}
											}
										}
									}
								}
							}

							/** Check for new page. **/
							for(WebElement newpage : ElementParser.accessParser().getListOfElements("span", newkey)){
								if(null != newpage.getAttribute("aria-label") && newpage.getAttribute("aria-label").equals("Go to next page")){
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
						}
					}
				}
			return comment_text;
	}
}

