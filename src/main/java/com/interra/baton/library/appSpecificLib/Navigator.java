package com.interra.baton.library.appSpecificLib;

import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;

public  class Navigator {
	
	private static final HashMap<String, String> menumap = new HashMap<String, String>(){
		{
			//TABS AND THEIR SUBTABS
			put("Search","TASKS");
			put("Profiles","TASKS");
			put("Tasks","TASKS");
			
			put("Test Plans","PLANNER");
			put("Test Plan Settings","PLANNER");
			put("Alerts","PLANNER");
			put("Reports","PLANNER");

			put("Images","PLANNER");
			
			put("Explorer","FOLDERS");
			put("Smart Folders","FOLDERS");
			put("Bookmarks","FOLDERS");
			put("Watch Folders","FOLDERS");
			
			put("Checker Servers","SETUP");
			put("Content Locations","SETUP");
			put("Accounts","SETUP");
			//put("Resource Ownership","SETUP");
			put("Network Services","SETUP");
			put("Baton Services","SETUP");
			put("License","SETUP");
			put("DRM","SETUP");
			put("Scaling","SETUP");
			put("Expansions","SETUP");
			put("Others","SETUP");
			
			//3RD LEVEL ITEMS for TASKS
			put("All Tasks","Tasks");
			put("Pending Tasks for Review","Tasks");
			put("Tasks in Queue","Tasks");
			put("Tasks in Progress","Tasks");
			
			//3RD LEVEL FOR others
			put("Sections","Test Plans");
			put("Audit Logs","Test Plans");
			
			put("Verification Settings","Test Plan Settings");
			put("Conformance Checks","Test Plan Settings");
			put("Word Lists","Test Plan Settings");
			put("Eyeball QC","Test Plan Settings");
			put("Dictionaries","Test Plan Settings");
			put("Images","Test Plan Settings");
			put("Vendor Database","Test Plan Settings");		
			put("Encrypted OAR","Test Plan Settings");	
			
			put("E-mail Alert Templates","Alerts");
			put("E-mail Address Book","Alerts");
			put("AWS Notifications","Alerts");
			
			put("Report Templates","Reports");
			put("PDF Report Settings","Reports");
			
			put("Virtual Smart Folders","Smart Folders");
			put("Global Settings","Smart Folders");
			
			put("Ignored Files","Explorer");
			
			put("Content Location Mapping","Checker Servers");
			put("Test Plan Mapping","Checker Servers");
			put("Profiler Mapping","Checker Servers");
			
			
			put("Users","Accounts");
			put("Resource Ownership","Accounts");
			put("Groups","Accounts");
			put("Roles","Accounts");
			put("Account Policy","Accounts");
			put("LDAP Server","Accounts");
			put("SAML Settings","Accounts");
			
			
			put("Mail Server","Network Services");
			put("SNMP Managers","Network Services");
			put("License Server","Network Services");
			put("Cloud Server","Network Services");
			
			put("Verification Managers","Baton Services");
			put("Databases","Baton Services");
			put("Database Manager","Baton Services");
			put("BCC","Baton Services");
			put("Baton+","Baton Services");
			put("Winnow","Baton Services");
			

			put("DRM Servers","DRM");
			put("Encrypted DCP","DRM");
			
			put("Baton System Settings","Others");
			put("Database Backup Schedule","Others");
			put("Database Backup Repository","Others");
			put("Database Packing Schedule","Others");
			put("Task Cleanup Policy","Others");
			put("Log Cleanup Policy","Others");
		}
	};
	
	/**************************
	 * 
	 * @param menuitem the name attribute of the element to be clicked
	 * @returns 1 if passed other if failed
	 */
	public static int navigateTo(String menuitem)
	{	
	int status = 1;
	WebElement el = null;
	try{
		if(menuitem.equals("PLANNER"))
		{		Browser.getBrowserInstance().getDriverInstance().get(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().split("#")[0].toString()+"#Planner/TestPlans");
				status =1;
		}
		else if(menuitem.equals("TASKS")  )
		{		Browser.getBrowserInstance().getDriverInstance().get(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().split("#")[0].toString()+"#Tasks/Tasks/All");
				status =1;
		}else if(menuitem.equals("FOLDERS"))
		{		Browser.getBrowserInstance().getDriverInstance().get(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().split("#")[0].toString()+"#Folders/Explorer/Browse");
				status =1;
		}
		else if(menuitem.equals("SETUP"))
		{		Browser.getBrowserInstance().getDriverInstance().get(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().split("#")[0].toString()+"#Setup/CheckerServers/CheckerServers");
				Browser.getBrowserInstance().delay(3);
				status =1;
		}else
		{
		status *= navigateTo(menumap.get(menuitem));
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(1);
		el = Browser.getBrowserInstance().getDriverInstance().findElement(By.name(SuiteUtility.accessSuiteUtility().getValue(menuitem)));
		TLM.accessTLM().addReport("CLICKING ON ITEM " + menuitem ,1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(el),1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(1);
			try{if(el.isDisplayed())
				{
				WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(el);
					Browser.getBrowserInstance().delay(1);
				}
				}catch(Exception e){
//					System.out.println("execution in enchancement"  + e.getMessage() + e.getStackTrace());
					}
		}
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
	}catch(Exception e)
	{
		TLM.accessTLM().addReport("EXCEPTION CAUGHT IN CLICKING ON MENU ITEM "  + menuitem + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
		status=0;
	}
	Browser.getBrowserInstance().delay(2);
	return status;
	}
	
	public static void navigateToURLPath(String url) {
		try {
			TLM.accessTLM().addReport(" Navigate to -- " +  url , 1);		
			Browser.getBrowserInstance().getDriverInstance().navigate().to(url);
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			TLM.accessTLM().addReport("Navigation complete. Current URL: " + Browser.getBrowserInstance().getDriverInstance().getCurrentUrl(), 1);
		 } catch (Exception e) {
		        TLM.accessTLM().addReport("Navigation failed for URL: " + url + " due to: " + e.getMessage(), 2);
		        e.printStackTrace();
		    }

	}
	
//	public static int navigateTo(String menuitem)
//	{	
//	int status = 1;
//	menuitem = "Planner/Reports/ReportTemplates";
//	WebElement FirstLevel = null;
//	WebElement SecondLevel = null ;
//	WebElement ThirdLevel = null;
//	WebDriver driver = Browser.getBrowserInstance().getDriverInstance(); 
//	int count = menuitem.split("/").length;
//	switch(count){
//	case 1 :  FirstLevel =  driver.findElement(By.xpath("//span[text()='" + menuitem.split("/")[0].toUpperCase() + "']"));
//	          WebUtility.accessWebUtility().clickElement(FirstLevel);
//	          break;
//	case 2 : FirstLevel =  driver.findElement(By.xpath("//span[text()='" + menuitem.split("/")[0].toUpperCase() + "']"));
//    		 WebUtility.accessWebUtility().clickElement(FirstLevel);
//    		 Browser.getBrowserInstance().delay(2);
//    		 SecondLevel =  driver.findElement(By.xpath("//a[@menuitem = '"+ menuitem.split("/")[0] + "/" + menuitem.split("/")[1]+"']"));
//    		 WebUtility.accessWebUtility().clickElement(SecondLevel);
//    		 Browser.getBrowserInstance().delay(2);
//    		 break;
//	case 3 : FirstLevel =  driver.findElement(By.xpath("//span[text()='" + menuitem.split("/")[0].toUpperCase() + "']"));
//	 		 WebUtility.accessWebUtility().clickElement(FirstLevel);
//	 		 Browser.getBrowserInstance().delay(2);
//	 		 SecondLevel =  driver.findElement(By.xpath("//a[@menuitem = '"+ menuitem.split("/")[0] + "/" + menuitem.split("/")[1]+"']"));
//	 		 WebUtility.accessWebUtility().clickElement(SecondLevel);
//	 		 Browser.getBrowserInstance().delay(2); 
//	 		 ThirdLevel =  driver.findElement(By.xpath("//a[@menuitem = '"+ menuitem.split("/")[0] + "/" + menuitem.split("/")[1] + "/" + menuitem.split("/")[2]+"']"));
//	 		 WebUtility.accessWebUtility().clickElement(ThirdLevel);
//	 		 Browser.getBrowserInstance().delay(2); 
//	 		 break;
//	default : System.out.println("Wrong argument send.");
//	}
//	
//	
//	return status;
//	}
	
	
}
