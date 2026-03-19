package com.interra.baton.testcaseSuite.Settings;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0660_2 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Error message is logged in z3.log file when a task is rescheduled in Baton and not found at its content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0660_2");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public POS_GUI_S0660_2 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S660_2",1);
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *",SuiteUtility.accessSuiteUtility().getLocalTestStreamPath());
		ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);

		/** Create new folder.*/
		String new_Sharedpath = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+"\\temp3";
		File newDir = new File(new_Sharedpath);
		if(newDir.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder already exist.", 1);
		}else{
			newDir.mkdir();
		}
		
		/** Copy file in Local location.*/
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(new_Sharedpath);
		
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SharedPath + "\\MXFStreams\\Arte\\HD", new_Sharedpath);
		
		/**  Schedule a Task. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(new_Sharedpath + "/034755-143-A_1_H_0002143.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(new_Sharedpath);
		
		String[] TaskName = {"034755-143-A_1_H_0002143.mxf"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  Reschedule Button....", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(wb,"reschedulebtn") == 1 ? 1 : 0, 1);
		
		int flag = 0;
		HashMap<String, HashMap<String, String>> map1 = MonitorTask.accessMonitorTask().getSummarizeResult();
		HashMap<String, String> s = map1.get("Task Status Summary");
		if(s.toString().contains(SuiteUtility.accessSuiteUtility().getValue("Cancelled"))) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] :  Task is cancelled.",1, "EQ", flag, 1);
		
	    flag = 0;
		try
        {
            String Data = new_Sharedpath + "/034755-143-A_1_H_0002143.mxf does not exist for task";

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
                if(str.get(i).contains(Data))
                {
                	System.out.println(str.get(i));
                    flag = 1;
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Error message for rescheduling from Local Path will be displayed in z3.log.....", 1, "EQ",
				flag, 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S660_2",1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		/** Delete new folder.*/
		String new_Sharedpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1\\temp3";
		File newDir = new File(new_Sharedpath);
		newDir.delete();
		
		/** Delete new folder.*/
		String[] loc = {SuiteUtility.accessSuiteUtility().getLocalTestStreamPath() + " on " + SuiteUtility.accessSuiteUtility().getSystemName()};
		ContentLoc.accessContentLoc().deleteConLocation(loc, 1);
     }
}

