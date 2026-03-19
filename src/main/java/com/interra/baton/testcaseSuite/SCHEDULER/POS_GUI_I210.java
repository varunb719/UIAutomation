package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I210 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
 
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that file is scheduled manually properly.when MS-DOS style listing is configured in FTP server.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I210");
		attributeMap.put("SVN_REVISION","73502");
	}

	public POS_GUI_I210 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I210.", 1);
		//create a user map.
		
		String FileName = "B000016581S0.ism";
		String pathtocopyfrom = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression"
				+ "/BatonQA/StreamsforPriorityRegression/PackageFormat/ISMC/DirecTV/B000016581S0.ism";
		String PathtoCopyLocal = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(pathtocopyfrom,PathtoCopyLocal);
		String Iptopastefile = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		String Ftppath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
		String FtpPathasFTP = SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/watch_1";
		String BatchFilepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +"doc";
		
		//add text to attach file.
		try {
			File fileOne = new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc/ftpscript.txt");
			BufferedWriter bw = new BufferedWriter(new FileWriter(fileOne));
			bw.write("open "+Iptopastefile);
			bw.append(System.lineSeparator());	
			bw.write("btngui");
			bw.append(System.lineSeparator());
			bw.write("btngui");
			bw.append(System.lineSeparator());
			bw.write("cd /batondump/WatchDump/watch_1");
			bw.append(System.lineSeparator());
			bw.write("pwd");
			bw.append(System.lineSeparator());
			bw.write("ascii");
			bw.append(System.lineSeparator());
			bw.write("put \""+PathtoCopyLocal+"/"+FileName+"\"");
			bw.append(System.lineSeparator());
			bw.write("disconnect");
			bw.append(System.lineSeparator());
			bw.write("quit");
			bw.append(System.lineSeparator());
			bw.close();
			}
		catch (Exception e1) {}
		
		try {
			Process p =  Runtime.getRuntime().exec("cmd /c run.bat", null, new File(BatchFilepath));
	        p.waitFor();
	    } catch (Exception ex) {
	    	System.out.println(ex.getMessage());
	    }
		
		Folders.accessFolders().scheduleTask(FtpPathasFTP+"/"+FileName,"Global Test Plan With all check enable","null");
		ArrayList<String> list=new ArrayList<String>();
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
        if(list.size()==1 && list.get(0).equals("B000016581S0.ism")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is Scheduled.......", 1,"EQ",1,1);
        	 
        }
        else{
        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled .......", 1,"EQ",1,1);
        	 return;
        }
        
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// Get mail content.
		Browser.getBrowserInstance().delay(5);
		/** Check in Z3 log.*/
		int flag = 0 ;
		File file1 = new File("C:\\Baton\\api_server\\var\\log" );
		if(file1.isFile()){
			BufferedReader br = null;
			try {
				String sCurrentLine;
				br = new BufferedReader(new FileReader("C:\\Baton\\api_server\\var\\log" ));
				while ((sCurrentLine = br.readLine()) != null) {
					if(sCurrentLine.toString().contains("Task Finished ftp:/btngui@"+Iptopastefile+"/BatonDump/WatchDump/watch_1/"+FileName)){
						flag= 1 ;
						break;
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : File has been copied through FTP ans is correctly schduled.",1,"EQ",flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I209.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
	
	String Ftppath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
	String PathtoCopyLocal = "D:/WorkSpace_7.0/TestStreams/B000016581S0.ism";
	SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Ftppath);
	SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PathtoCopyLocal);
	SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc/ftpscript.txt");
	try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}
	catch(Exception e){
		
	}
}
}
