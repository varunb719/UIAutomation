package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_0013 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton; 
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the details present in VR when user opens Error tab of Verification Report..>");
		attributeMap.put("JIRA_ID", "BTN-26085");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_C_0013");
		attributeMap.put("SVN_REVISION","72996");	
	}
	public VR_C_0013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0013.",	1);
		/** Schedule a file for Running Search. **/		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
		int flag=0;
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 //A Triangle link for node expansion and collapsing ( should have tool tip "Collapse All" when expended and "Expand All" when collapsed)
		 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
	        	if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){
	        		flag+=1;
	        		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of filename  Shakira .. ",1,"EQ",1, 1);
	        		break;
	        	}
	        }
		 Browser.getBrowserInstance().delay(2);
		 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
	        	if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("collapseAll")){
	        		flag+=1;
	        		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the collapseAll  button of VR of filename  Shakira .. ",1,"EQ",1, 1);
	        		break;
	        	}
	        }
		//"Configure Report Display" utility at upper part.
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
	    		try{
	    			if(elem.getAttribute("title").equals("Configure Report Display")){
	    				flag+=1;
	    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Configure Report Display utility at upper part. ",1,"EQ",1, 1);
		        		break;
	    				}
	    			}catch(Exception e){}
		}
	    for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
		    		try{
		    			if(elem.getAttribute("data-dojo-attach-point").equals("ignoreErrBtn")){
		    				System.out.println("ignore "+elem.getText());
		    				}		    				
		    			if(elem.getAttribute("data-dojo-attach-point").equals("restoreErrorsicon")){
		    				System.out.println("restore "+elem.getText());
		    			}		    			
		    			}catch(Exception e){}
		    		}		
		//Error listing with columns :Error,Synopsis,Timecode(if present),Type(if selected),Severity.
		String[] str_arr = {"#", ""+SuiteUtility.accessSuiteUtility().getValue("Type")+"", ""+SuiteUtility.accessSuiteUtility().getValue("Synopsis")+"", ""+SuiteUtility.
				accessSuiteUtility().getValue("Description")+"",  ""+SuiteUtility.accessSuiteUtility().getValue("Duration")+"", ""+SuiteUtility.accessSuiteUtility().
				getValue("Start")+"", ""+SuiteUtility.accessSuiteUtility().getValue("End")+"", ""+SuiteUtility.accessSuiteUtility().getValue("Item")+""};
		List str_list = new ArrayList<String>(Arrays.asList(str_arr));
		ArrayList<String> list1 = new ArrayList<String>();
		for (WebElement wbElem :ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj()))
    	{
        	String Node = null;
        	if(null!=wbElem.getAttribute("trackname")){
        		Node = wbElem.getAttribute("trackname");
		for (WebElement wbElem1 :ElementParser.accessParser().getListOfChildElements(wbElem)){
 			if(wbElem1.getTagName().equals("div") && wbElem1.getAttribute("role")!=null && wbElem1.getAttribute("role").equals("presentation"))
 			{
 				List<WebElement> list= ElementParser.accessParser().getListOfElements("table",wbElem);
 				
 				Table objTable0 = new Table(list.get(0));
 				int Row0 = objTable0.getRowCount();
                int Col0=objTable0.getColCountOfRow(Row0-1);
            	for(int row=0;row<Row0;row++)
				    {
				       for(int col=0;col<Col0;col++){
				    	   if(objTable0.getCellInstance(row,col).getText()!=null && objTable0.getCellInstance(row,col).getText().length() > 0){
				    		   list1.add(objTable0.getCellInstance(row,col).getText().trim());
				    	   }					    	   
				       }				   
		    	    }
 				}
			}
		}}
		System.out.println(list1);
		System.out.println(str_list);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : #,Type,Severity,Description,Synopsis,Duration,Start,End,Item",1,"EQ",list1.equals(str_list)==true?1:0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0013 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	  
	  }
}
