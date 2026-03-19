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
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0172 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that re-execute post QC action is available for tasks scheduled through Smart Folders.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0172, VR_F_0178");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0172(Browser browser) {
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
		
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated forVR_F_0172, POS_GUI_R1070.",1);
		 
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		 SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		 SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**Change the Smart folder to Advance mode */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  /**
		   * Now Click on Resume watching 
		   */
		 String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		 SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/10 minutes.mxf",path);
		 ArrayList<String> list=new ArrayList<String>();
		 list.add(path);
		 SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		 list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
	     list.remove("");
	     if(!list.get(0).trim().equals("10 minutes.mxf")) {
			  list.remove(0);
		  }
	     TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained as : "+list, 1);
	     WebUtility.accessWebUtility().refreshBrowser();
	     if(list.get(0).equals("10 minutes.mxf")){
    	 this.objBrowser.objTLM
 		.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder..................", 1,"EQ",1,1);
   
	     }
	     else{     
	     this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder......", 1,"EQ",0,1);
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		Browser.getBrowserInstance().delay(5);
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "The number of audio tracks in the System Stream does not match the specified criteria.");
		data1.put("nodename", "MXF");
		data1.put("ignore", "yes");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		Browser.getBrowserInstance().delay(1);
		VerificationReport.accessVerificationReport().ReRunPostQCActions("Close");
		
		int flag = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
    	WebElement wb  = Elemantparse.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Re-Run Post QC Actions"))){
    				flag = 1;
    				break;
    			}
    		}catch(Exception e){}
    	}
    	this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Re-Run Post QC Actions button found", 1,"EQ",flag,1);
    	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0172, POS_GUI_R1070..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		
	}
}