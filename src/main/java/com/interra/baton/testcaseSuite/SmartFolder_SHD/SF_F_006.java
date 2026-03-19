package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_006 {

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
		attributeMap.put("SCENARIO","Verify that execute script through Virtual Smart Folder is happening.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_006");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_006(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_006 ..... ",
		
						1);
		
		
		
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String path1=SuiteUtility.accessSuiteUtility().getLocalResourcePath()+File.separator+"batonDump"+File.separator+"WatchDump"+File.separator+"quar_2";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path1);
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
	    
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/AM_trailer_low.mp4", path);
	    
	    
	    
	
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_06"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	
		/**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
		  
		  
		  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_06"});
		  outermap.put("VirtualSmartFolder", innemap4);
		  innemap.put("Filter Name",new String[]{"PREQC"} );
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		  
		  String executablePath=null;
			 String scriptPath=null;
			  if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				 executablePath=SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe";
				 scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump"+File.separator+"Script"+ File.separator +"Script.py";
			 }
			 else{
				 executablePath="/Applications/Baton/python/Python"; 
				 scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/Script/Script.py";
			 } 
		    
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap4 = new TreeMap<String, String[]>();
		   
		   innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_06"});
			  outermap.put("VirtualSmartFolder", innemap4);
			  innemap.put("Filter Name",new String[]{"POSTQC"} );
			  outermap.put("Basic Information", innemap);
			  inneMap1.put("Content", new String[]{"Content Type","is in","MP4 File"});	
			  outermap.put("Criteria selection:", inneMap1);
			  inneMap2.put("Execute Script", new String[]{"Synchronous","3000",executablePath,scriptPath});
			  outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  
		   	map= new TreeMap<String, String[]>();
			map.put("Path",new String[]{path});
			map.put("Name:",new String[]{ "SmartFolderAutomation"});
			
			SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		 
				   outermap= new TreeMap<String, TreeMap<String,String[]>>();
				   innemap= new TreeMap<String, String[]>();
				   inneMap1= new TreeMap<String, String[]>();
				   inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name",new String[]{"PREQC"} );
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("Process", new String[]{"Virtual_SF_06"});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
				  
				
			
		    
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		  SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		  list.clear();
		
		  list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if(list.size()==2 && list.contains("Shakira.mp4") &&  list.contains("AM_trailer_low.mp4")){
			this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] : Correct files has been scheduled...............", 1,"EQ",1,1);
 
				  }
				else{
				this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] : Correct files has been scheduled.....   "+ list+".................", 1,"EQ",0,1);
					}
	
	
	 MonitorTask.accessMonitorTask().waitForTaskFinished();
	 
	 int count = 0;
	 int flag=0;
	 
	 System.out.println(path1);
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
  				" [ REPORT | Smart Folder ] :MESS :Excution of the Script set through Virtual Smart folder is running fine is running fine......................"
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
						" [ Testcase | cleanState ] : Execution initiated for SF_F_006..... ",
						1);
		/**  Delete Task. */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		}
		catch(Exception e){
			
		}
		try{
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_06");
			}
			catch(Exception e){
				
			}
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(movelocation);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String copyLocation= SuiteUtility.accessSuiteUtility().getLocalResourcePath()+File.separator+"batonDump"+File.separator+"WatchDump"+File.separator+"quar_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
	}
}
