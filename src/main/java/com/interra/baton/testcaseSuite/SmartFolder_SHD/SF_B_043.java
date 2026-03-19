package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_B_043 {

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
						"<Check for unicode and special character in description column while registering smart folder'.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_B_043");
		attributeMap
				.put("SVN_REVISION",
						"73054");
	}

	public SF_B_043(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_B_043 ..... ",
		
						1);
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		map.put("Description:", new String[]{"watch_뮻호뮻호1"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
	    
	    
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
		
		Browser.getBrowserInstance().delay(2);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		//To Check in Master need to do it as 
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("upButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Up button in header Section", 1);   
			}
		}
		
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				path=path.replaceAll("/", "\\\\");
				
			}
			List<WebElement> l= new ArrayList<WebElement>();
			Browser.getBrowserInstance().delay(5);
			  int fileName = -1;
			int  pathName=-1;
			int  Status=-1;
			  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				  Table objTable = new Table(elem);
					fileName = objTable.getColIdxOfHeader("Name");
					pathName=objTable.getColIdxOfHeader("Folder Path");
					Status=objTable.getColIdxOfHeader("Status");
					if (fileName > 0 && pathName>0 && Status>0)
						
						break;
			  }
		      	   l= new ArrayList<WebElement>();
		      	  l=ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		      	  l.remove(0);
		      	  
		      	if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
		      		path=path.replaceAll("/", "\\\\");
					System.out.println("The path value is    "+path);
				}
				else{
					System.out.println("Code is running in Mac");
				}
				
		      	  int flag=0;
			  for (WebElement elem : l){
	    Table objTable = new Table(elem);
			       if(objTable.getTextOfCell(0, pathName).equals(path)){
			    	   for(WebElement element:ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(0, Status))){
			    		   System.out.println("The Value under that is   "+element.getAttribute("class"));
			    		   
			    		   if(null!=element.getAttribute("class") && element.getAttribute("class").equals("notwatchedicon")){
			    			 flag=1;  
			    			   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : that “scan status” when smart folder is “Being watched” state and user click on “Suspend Watching”...... ", 1, "EQ", 1, 1); 	   
			    		      break;
			    		   }
			    	   }
			    	  
			       }
		    
			  }
			  for (WebElement elem : l){
				    Table objTable = new Table(elem);
						       if(objTable.getTextOfCell(0, pathName).equals(path)){
						    	   for(WebElement element:ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(0, Status))){
						    		   System.out.println("The Value under that is withoutfiltersicon   "+element.getAttribute("class"));
						    		   
						    		   if(null!=element.getAttribute("class") && element.getAttribute("class").equals("withoutfiltersicon")){
						    			  flag=2;
						    			   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : All the information in registered smart folder should be displayed blank. ...... ", 1, "EQ", 1, 1); 	   
						    		      break;
						    		   }
						    	   }
						    	  
						       }
					    
						  }
			  this.objBrowser.objTLM
				.addReport(" [Report::SmartFolderRegister] : All the information in registered smart folder should be displayed blank. .. .......", 1,"EQ",flag,2);  
			  
			  
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_B_043 ..... ",
						1);
		/**  Delete Task. */
		 
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	}
}
