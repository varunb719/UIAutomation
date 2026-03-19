package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J408 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify Administrative Actions-> 'Reschedule All Cancelled Tasks' button works fine . "
				+ "-if file is accessible from deleted content location. "
				+ "-for Shared Location.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J408"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J408 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J408.", 1);
		
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/MP3";
		String path = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath()+"/Baton/Baton Regression/Oliver_Data/Data2/LargeStreams/GXF/Rainbow/AH02447903";
		String path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams";
		String path3 = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath()+"/Baton/Baton Regression/Oliver_Data/Data2/LargeStreams/GXF/Rainbow/AH02447904";
		
		SuiteUtility.accessSuiteUtility().filecopy(path1+"/ABC",path2);
		SuiteUtility.accessSuiteUtility().filecopy(path1+"/abc.h264",path2);
		SuiteUtility.accessSuiteUtility().filecopy(path1+"/ABC.mxf",path2);
		SuiteUtility.accessSuiteUtility().filecopy(path1+"/aBcSDf.ts",path2);
		SuiteUtility.accessSuiteUtility().filecopy(path,path2);
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *", path2);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		if(ContentLoc.accessContentLoc().isContentLocationExists(path2, 1)){
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists",1);
		}else{
			/** Register a Shared location */
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		map = new TreeMap<String, String>();
		map.put("Location *", path1);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		if(ContentLoc.accessContentLoc().isContentLocationExists(path1, 1)){
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists",1);
		}else{
			/** Register a Shared location */
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("ALLFORMATTESTPLAN_NEW");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path1);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
//		Folders.accessFolders().scheduleTask(path1+"/MP3", "AllFormatTestPlan", "Normal");
		
		Navigator.navigateTo("TASKS");
		
		MonitorTask.accessMonitorTask().adminAction("Cancel All Tasks In Queue");
		
 		String[] contentLocArr = {path1 };
 		try {
 			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
 		} catch (Exception e) {
 			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Location has not been registered initially. ", 1);
 		}
 		
// 		ArrayList<String> files = new ArrayList<>();
// 		files.add(path2+"/ABC");
// 		files.add(path2+"/abc.h264");
// 		files.add(path2+"/ABC.mxf");
// 		files.add(path2+"/aBcSDf.ts");
 		
 		
 		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("ALLFORMATTESTPLAN_NEW");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path2+"/ABC");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("ALLFORMATTESTPLAN_NEW");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path2+"/abc.h264");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("ALLFORMATTESTPLAN_NEW");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path2+"/ABC.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("ALLFORMATTESTPLAN_NEW");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path2+"/aBcSDf.ts");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("ALLFORMATTESTPLAN_NEW");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("ALLFORMATTESTPLAN_NEW");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path3);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
 		
// 		Folders.accessFolders().scheduleTask(path2+"/TestStreams/UniCodeMP3", "AllFormatTestPlan", "Normal");
 		
 		Navigator.navigateTo("TASKS");
		
		MonitorTask.accessMonitorTask().adminAction(SuiteUtility.accessSuiteUtility().getValue("Cancel All Tasks In Queue"));
		
		MonitorTask.accessMonitorTask().adminAction(SuiteUtility.accessSuiteUtility().getValue("Reschedule All Cancelled Tasks"));
		
		Browser.getBrowserInstance().delay(3);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Browser.getBrowserInstance().delay(3);
		
 		Navigator.navigateTo("TASKS");

		String finished = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@name='Finished']")).getText();
		String total = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@name='Total']")).getText();
		String cancelled = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@name='Cancelled']")).getText();
		
		System.out.println(finished+ " "+total+" "+cancelled);
		
		int flag=0;
		if(Integer.parseInt(finished)+Integer.parseInt(cancelled)==Integer.parseInt(total)){
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tasks from CL1 and CL2 are rescheduled", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J408.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path2+"/ABC");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path2+"/abc.h264");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path2+"/ABC.mxf");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path2+"/aBcSDf.ts");
		String[] contentLocArr = {path2 };
 		try {
 			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
 		} catch (Exception e) {
 			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Location has not been registered initially. ", 1);
 		}
	}
}
