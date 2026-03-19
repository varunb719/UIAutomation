package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_554 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Check that Execute script option is working fine if we give the path of the exe and script to execute in Asyncronous mode with python......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_554");
		attributeMap
				.put("SVN_REVISION",
						"74152");
	}

	public SF_A_554(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_554 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		 String path1=SuiteUtility.accessSuiteUtility().getLocalResourcePath()+"/batonDump/WatchDump/quar_2";
		 SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path1);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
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
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 String executablePath=null;
		 String scriptPath=null;
		  if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			  executablePath = SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe";
			 scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"\\batonDump\\Script\\Script.py";
		 }
		 else{
			 executablePath="/Applications/Baton/python/Python"; 
			 scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/Script/Script.py";
		 }
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Execute Script", new String[]{"Asynchronous",executablePath,scriptPath});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     if(list.size()==1 && list.contains("Shakira.mp4")){
       	 this.objBrowser.objTLM
    		.addReport(" [Report::SmartFolder] : Files are not getting Schedule..................", 1,"EQ",1,1);
      
       }
	     else{
	     this.objBrowser.objTLM
 		.addReport(" [Report::SmartFolder] : Files are not getting Schedule..................", 1,"EQ",0,1);
	     return;
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
	     Browser.getBrowserInstance().delay(50);
		 int count = 0;
		 int flag=0;
		  
			while(count<30){
				
				List<String> scriptpath= new ArrayList<String>();
				scriptpath=this.searchFiles(new File(path1),"(.*)", "pattern");
			    	if(scriptpath.size()==1 && scriptpath.contains("10 minutes.mxf")){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :Excution of the Script is running fine.............."
			      						 + " .. ", 1, "EQ", 1, 1);
			    	flag=1;
			    		break;
			    	}
			    	
				
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Excution of the Script is running fine......................"
	  						 + " .. ", 1, "EQ", flag, 1);
			
			
			
			
	}
	
	 public List<String> searchFiles(File directory, String searchString, String searchType) {
	    	String s1= directory.toString();
	    	System.out.println("The value of the String is  "+s1);
	        List<String> listFiles = new ArrayList<String>();
	        for(File fileName : directory.listFiles()) {
	            if(fileName.isDirectory()) {
	                listFiles.addAll(searchFiles(fileName, searchString, searchType));
	            }
	            else {
	                if(searchType.equals("name")) {
	                    if(fileName.getName().equals(searchString)) {
	                        listFiles.add(fileName.getAbsolutePath());
	                    }
	                }
	                else if(searchType.equals("pattern")) {
	                    Pattern p = Pattern.compile(searchString);
	                    Matcher m = p.matcher(fileName.getName());
	                    if(m.matches()) {
	                        String s= fileName.getAbsolutePath();
	                        String [] array=null;
	                        if(s.contains("\\")){
	                        array=s.split("\\\\");	
	                        }
	                        if(s.contains("/")){
	                            array=s.split("/");	
	                            }
	                        if(array.length!=0){
	                    	int length =array.length;
	                        listFiles.add(array[length-1]);
	                    
	                        }
	                        }
	                }
	            }
	        }
	        String del=null;
	        for(String s :listFiles){
	        	if(s.contains("Thumbs.db")){
	        		del=s;
	        		break;
	        	}
	        }
	        listFiles.remove(del);
	       
	        return listFiles;
	    }

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_554 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String copyLocation= SuiteUtility.accessSuiteUtility().getLocalResourcePath()+"/batonDump/WatchDump/quar_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
	
	}
}
