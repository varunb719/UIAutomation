package com.interra.baton.testcaseSuite.Settings;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0660 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Error message is logged in z3.log file when a task is rescheduled "
				+"in Baton and not found at its content location.Repeat this scenario for all content location Local, Shared, FTP, AMP.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S660");
		attributeMap.put("Edition", "NotStandard");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public POS_GUI_S0660 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S660",	1);
		
		/** Copy file in FTP location.*/
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String FTPpath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"\\WatchDump\\watch_1";
		File file = new File(FTPpath);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FTPpath);
		
		if(file.exists()){
		file.delete();
		}
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SharedPath+"/MXFStreams/Arte/HD", FTPpath);
		
		
		/**  Schedule a Task. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/watch_1/034755-143-A_1_H_0002143.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FTPpath);
		
		String[] TaskName = {"034755-143-A_1_H_0002143.mxf"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  Reschedule Button....", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(wb,"reschedulebtn") == 1 ? 1 : 0, 1);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		/* Get summary result */
		HashMap<String, HashMap<String, String>> map1 = MonitorTask.accessMonitorTask().getSummarizeResult();
		int cancelledTask = Integer.parseInt(map1.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Cancelled")));
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Error toaster message is appearing appropriately.....", 1, "EQ",cancelledTask, 1);
		Browser.getBrowserInstance().delay(3);
		int flag = 0;
		try
        {


            File file1 = new File("C:\\Baton\\checker_server\\var\\logs\\cs.log");

            BufferedReader in = new BufferedReader(new FileReader(file1));
            String stt;
            
            List<String> str = new ArrayList<String>();
            while((stt = in.readLine()) != null)
            {
                if(stt != null)
                {
                    str.add(stt);
                }
            }
            for(int i = 0; i < str.size(); i++)
            {
                if(str.get(i).contains("reason Cancelled: Media file doesn't exist on content location") && str.get(i).contains(SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/watch_1/034755-143-A_1_H_0002143.mxf"))
                {
                    flag = 1;
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Error message for rescheduling from FTP location displayed in z3.log.....", 1, "EQ",
				flag, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S660",1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
     }
}