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
import java.util.TreeMap;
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

public class POS_GUI_I211 {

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
		attributeMap.put("SCENARIO","<Verify that file is scheudled properly through Smart folder.-when MS-DOS style listing is configured in FTP server.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I211");
		attributeMap.put("SVN_REVISION","73239");
	}

	public POS_GUI_I211 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I211.", 1);
		//create a user map.
		String FileName = "bodyguard.mp4";
		String pathtocopyfrom = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP4Streams/bodyguard.mp4";
		String PathtoCopyLocal = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(pathtocopyfrom,PathtoCopyLocal);
		String Iptopastefile = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		String Ftppath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
		String FtpPathasFTP = SuiteUtility.accessSuiteUtility().getFTPLocation()+"/WatchDump/watch_1";
		String BatchFilepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc";
		
		try {
			File fileOne = new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc/ftpscript.txt");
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
			bw.write("put "+PathtoCopyLocal+"/"+FileName);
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
	    }
		//Create A Smart Folder
		 String path=SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/watch_1";
		 String moveLocation= SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/play_1";
		 String path1=SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
		 String moveLocation1= SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/play_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Global Test Plan With all check enable"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 /**
		  * Now Add Post QC
		  */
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
		
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
	        if(list.contains("bodyguard.mp4")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",0,1);
	        }
	        
	        MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag = 0 ;
		File file1 = new File("C:\\Baton\\checker_server\\var\\logs\\cs.log" );
		if(file1.isFile()){
			BufferedReader br = null;
			try {
				String sCurrentLine;
				br = new BufferedReader(new FileReader("C:\\Baton\\checker_server\\var\\logs\\cs.log" ));
				while ((sCurrentLine = br.readLine()) != null) {
						if(sCurrentLine.toString().contains("ftp://btngui@"+Iptopastefile+"/BatonDump/WatchDump/watch_1/"+FileName) && sCurrentLine.toString().contains("updated to database")){
						flag= 1 ;
						break;
					}
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] :File has been copied through FTP ans is correctly schduled from smart folder",1,"EQ",flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I211.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
	try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}
	catch(Exception e){
		
	}
	String Ftppath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
	SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Ftppath);
	SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/doc/ftpscript.txt");

}
}
