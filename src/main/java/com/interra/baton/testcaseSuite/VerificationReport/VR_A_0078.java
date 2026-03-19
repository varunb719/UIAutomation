package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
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

public class VR_A_0078 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that expand collapse triangle works fine for left pane.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0078,VR_C_0020,VR_A_0079");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_A_0078(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0078",	1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_SD_dolby_10_2.mxf");
		Browser.getBrowserInstance().delay(3);
		
		
		ElementParser Elemantparse1 = ElementParser.accessParser().processElementAsForm("EXPAND_COLLAPSE_HIERARCHY");
		WebElement wb1  = Elemantparse1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb1)){
			elem.click();
			break;
		}
		ArrayList<String> collapse = new ArrayList<String>(); 
		ElementParser Elemantparse2 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	WebElement wb2  = Elemantparse2.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb2)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(!elem.getText().equals("")){
    				collapse.add(elem.getText());
    				}
    			}
    		}  
    	TLM.accessTLM().addReport("[REPORT | Testcase] : collapse triangle works fine for left pane.",1,"EQ",collapse.size(),1);
    	/**************************************************************************************/
    	ElementParser Elemantparse3 = ElementParser.accessParser().processElementAsForm("EXPAND_COLLAPSE_HIERARCHY");
		WebElement wb3  = Elemantparse3.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb3)){
			elem.click();
			break;
		}
		
		ArrayList<String> expand = new ArrayList<String>(); 
		ElementParser Elemantparse4 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	WebElement wb4  = Elemantparse4.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb4)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(!elem.getText().equals("")){
    				expand.add(elem.getText());
    				}
    			}
    		}
    	TLM.accessTLM().addReport("[REPORT | Testcase] : expand triangle works fine for left pane.",1,"EQ",expand.size(),6);
    	/**************************************************************************************/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb1)){
			elem.click();
			break;
		}
    	
    	ElementParser treeparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
		int flag = 0;
		do{
			flag = 1;
			for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", treeparser.getElementObj())){
				try{
					if(elem.getAttribute("class").contains("dijitInline dijitTreeExpando dijitTreeExpandoClosed")){
						elem.click();
						flag = 0;
					}
				}catch(Exception e){}
				}
			}while(flag == 0);
    	
		ArrayList<String> expand2 = new ArrayList<String>(); 
		ElementParser Elemantparse6 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	WebElement wb6  = Elemantparse6.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb6)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(!elem.getText().equals("")){
    				expand2.add(elem.getText());
    				}
    			}
    		}
    	TLM.accessTLM().addReport("[REPORT | Testcase] : expand triangle works fine for left pane.",1,"EQ",expand2.size(),6);
		
    	TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the look and feel of "
    			+ "Content Hierarchy window present at left side( top)section.",1,"EQ",flag,1);
    	/**************************************************************************************/
    	VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
    	int result = 0;
    	ElementParser Parse1 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	WebElement pb1  = Parse1.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",pb1)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(elem.getText().equals("MXF")){
    				WebUtility.accessWebUtility().clickElement(elem);
        			break;
        			}
    			}
    		}
    	
    	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();
		for(WebElement key : ElementParser.accessParser().getListOfChildElements(wb)){
			if(null != key.getAttribute("trackname") && key.getAttribute("trackname").equals("MXF")){
				result = 1;
				break;
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : consistance is maintained with right pane as user "
				+ "clicks some node in left pane.",1,"EQ",result,1);
		/**************************************************************************/
		result = 0;
		Parse1 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	pb1  = Parse1.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",pb1)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(elem.getText().equals("MPEG2 Video")){
    				WebUtility.accessWebUtility().clickElement(elem);
        			break;
        			}
    			}
    		}
    	
    	elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		wb = elementparser.getElementObj();
		for(WebElement key : ElementParser.accessParser().getListOfChildElements(wb)){
			if(null != key.getAttribute("trackname") && key.getAttribute("trackname").equals("MPEG2 Video (ID=2,Parent=2)")){
				result = 1;
				break;
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : consistance is maintained with right pane as user "
				+ "clicks some node in left pane.",1,"EQ",result,1);
		/**************************************************************************/
		result = 0;
		Parse1 = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE");
    	pb1  = Parse1.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",pb1)){
    		if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
    			if(elem.getText().equals("AES3 Audio")){
    				WebUtility.accessWebUtility().clickElement(elem);
        			break;
        			}
    			}
    		}
    	
    	elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		wb = elementparser.getElementObj();
		for(WebElement key : ElementParser.accessParser().getListOfChildElements(wb)){
			if(null != key.getAttribute("trackname") && key.getAttribute("trackname").equals("AES3 Audio (ID=3,Parent=2)")){
				result = 1;
				break;
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : consistance is maintained with right pane as user "
				+ "clicks some node in left pane.",1,"EQ",result,1);
    	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0078.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}
