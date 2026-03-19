package com.interra.baton.testcaseSuite.Dashboard;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AN250 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Application installation drives for VM and CS correctly."
				+ "Verify that Baton shows  Free Space and Total Space in Resource Usage Page for Checkers.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN250, POS_GUI_AN251, POS_GUI_AN252");
		attributeMap.put("Edition", "NotMac");
		attributeMap.put("SVN_REVISION","74176");	
		attributeMap.put("Edition", "NotStandard");
	}
	public POS_GUI_AN250 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN250, POS_GUI_AN251, POS_GUI_AN252",	1);

		
		
		/** Naviagte to Health page **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("TOP_HEADER").getElementObj();
//		for(WebElement elem : wb.findElements(By.tagName("img"))){
//			if(elem.getAttribute("src").contains("icon_health.png"))
//			{
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Successfully clicked on Health Summary tab!!.",1,"EQ", 
//						WebUtility.accessWebUtility().clickElement(elem),1);
//				break;
//			}
//		}
		
	
		
		/** Get C: drive free space **/
		File file1 = new File("C:");
		
		long free_space = file1.getFreeSpace()/1024/1024/1024L;
		long total_space = file1.getTotalSpace()/1024/1024/1024L;
		Dashboard.accessDashBoards().goToBatonHealthPage("Resource Usage");
		
		
		int free_col = 0;
		int total_col = 0;
		int name_col = 0;
		TLM.accessTLM().addReport(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl(),1);
		int free_space_flag = 0;
		int total_space_flag = 0;
		//wb = ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}

//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");
		wb = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[contains(@class,'health-simple-table')]"));
		for (WebElement elemusage : ElementParser.accessParser().getListOfElements("table", wb)) {
		
				if(elemusage.isDisplayed()){
					Table obj = new Table(elemusage);
					for(int row=0; row <obj.getRowCount(); row++){
						if(row == 0){
							for(int col=0; col<obj.getColCountOfRow(0); col++){
								if(obj.getCellInstance(row, col).getText().toString().equals("Free Space (GB)"))
								{
									free_col = col;
								}
								if(obj.getCellInstance(row, col).getText().toString().equals("Total Space (GB)"))
								{
									total_col = col;
								}
								if(obj.getCellInstance(row, col).getText().toString().equals("Name"))
								{
									name_col = col;
								}
							}
						}else{
				
								if(obj.getCellInstance(row, free_col).getText().contains(String.valueOf(free_space)))
								{
									free_space_flag++;
								}
								if(obj.getCellInstance(row, total_col).getText().contains(String.valueOf(total_space)))
								{
									total_space_flag++;
								}
							
						}
					}
				}
			
		}
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_K022 ] : Baton would show Total Space and Free Space value of the drive where Baton VM is installed.!!.",1,"EQ", (free_space_flag == 2 && total_space_flag == 2) ? 1:0,1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AN250",1); 
     }
	  
	  private int return_list(ArrayList<String> list)
	  {
		  int result = 0;

		  for(int i = 0; i < list.size(); i++)
		  {
			  if(list.get(i).equals("Name") ||
					  list.get(i).equals("Installation Drive") ||
					  list.get(i).equals("Total Space (GB)") ||
					  list.get(i).equals("Free Space (GB)") ||
					  list.get(i).equals("Free Space (%)") ||
					  list.get(i).equals("Total Memory (MB)") ||
					  list.get(i).equals("Free Memory (MB)") ||
					  list.get(i).equals("Free Memory (%)"))
			  {
				  result++;
			  }
		  }

		  if(result == 8)
		  {
			  result = 3;
		  }

		  return result;
	  }
}

