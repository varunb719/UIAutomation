package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_0022 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a Proper Verification Report is generated for "
				+ "All Scheduled Files Whose Verification has Been Completed Validation of Info Tab >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0022");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_C_0022 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0022",	1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied TestPlan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		/*******************************************************************************************************/
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("Copied TestPlan");
		/************************** Change Required checks***********************************/
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Transport");
		/** Select check and log  **/
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("DVB Subtitle", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		/** Save Changes */
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(5);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Copied TestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/Mpeg2TPTStreams/DVBSub/DVBSub_NEWS24MAR2.MPG");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("DVBSub_NEWS24MAR2.MPG");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(5);
		ElementParser Elemantparse1 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	WebElement wb1  = Elemantparse1.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb1)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(elem.getText().equals("MPEG2 Transport")){
    				WebUtility.accessWebUtility().clickElement(elem);
        			break;
        			}
    			}
    		}
    	 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
	        	if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){
	        		wb.click();
	        		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the expand  button ",1,"EQ",1, 1);
	        		break;
	        	}
	        }
		HashMap<String, HashMap<String ,String>> data = new HashMap<String, HashMap<String ,String>>(); 
		
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
    	WebElement wb  = Elemantparse.getElementObj();
    	String key = "";
    	String value1 = "";
    	String outterkey = "";
    	int flag = 0;
    	HashMap<String ,String> innerdata = new HashMap<String ,String>();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
    		if(flag == 0){
    			if(elem.getTagName().equals("th") && elem.getText().equals("DVB Subtitle")){
        			outterkey = elem.getText().trim();
        			flag = 1;
        			}
    			}else{
    				if(elem.getTagName().equals("table") && elem.getText().contains("PID")){
    	    			Table tobj = new Table(elem);
    	    			for(int row = 0; row <tobj.getRowCount();row++){
    	    				innerdata.put(tobj.getCellInstance(row, 0).getText().trim(),tobj.getCellInstance(row, 1).getText().trim());
    	    				} break;
    	    			}
    				}
    		}
    	data.put(outterkey, innerdata);
    	System.out.println(data);
    	int result = 0;
    	if(data.containsKey("DVB Subtitle")){
    		if(data.get("DVB Subtitle").get("623").equals("English")){
    			if(data.get("DVB Subtitle").get("643").equals("English")){
    				if(data.get("DVB Subtitle").get("613").equals("English")){
    					if(data.get("DVB Subtitle").get("603").equals("English")){
    						result = 1;
    					}
    					
    				}
    			}
    			
    		}
    	}
    	TLM.accessTLM().addReport("[REPORT | Testcase] : Verify that baton report the DVB subtitle for transport streams.",1,"EQ",result,1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0022.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied TestPlan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}
