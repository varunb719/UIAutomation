package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_UGU92{
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

		/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that only admin user can view resource ownership page and change the owner of resources");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU92");
		attributeMap.put("SVN_REVISION","BTN-33725");
	}

	public POS_GUI_UGU92(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {		
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for SF_F_055 ..... ",

				1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
//		String [] account = {"user1","user2"};
//		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		/*
		 * 1.)Login to baton 7.5 or higher using admin user 
		 * 2.)Move to setup>accounts>Resource ownership page 
		 * 3.)logout and login with a user which is not having admin role
		 * 
		 * only admin user should be able to view "resource ownership" page and change the owner of resources
		 */
		
		Accounts.accessAccounts().createUserInGroup("user1" , "admin_rights");
		Accounts.accessAccounts().createUserInGroup("user2" , "user_rights");		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);

		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_UGU92"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		SmartFolder.accessSmartFolder().openVirtualSmartFolder("Virtual_SF_UGU92");

		
		Navigator.navigateTo("Resource Ownership");
		Browser.getBrowserInstance().delay(4);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Virtual Smart Folders");	
	//	WebUtility.accessWebUtility().selectFormButton(null, "Virtual Smart Folders");
		
		WebElement ResourceOwnerShip_VSF = AccountsOR.getDisplayedElement("ResourceOwnerShip_VSF");
		int ret = WebUtility.accessWebUtility().clickElement(ResourceOwnerShip_VSF);
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU92] :  VSF Clicked.", 1, "EQ",
				ret, 1);
		WebElement ResourceOwnerSF = SuiteUtility.accessSuiteUtility().getTDWithtext("Virtual_SF_UGU92");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Resource Ownership Virtual Smart Folder Folder Showing.",1,"EQ",1,(ResourceOwnerSF!=null)?1:0 );
		

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		//WebUtility.accessWebUtility().clickElement(
			//	SuiteUtility.accessSuiteUtility().getDivElement("edit"));
//		String xpath1= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
//		WebElement t1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1));
//		WebUtility.accessWebUtility().clickElement(t1);
//		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("user1");
//		String xpath2= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
//		WebElement t2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath2));
//		WebUtility.accessWebUtility().clickElement(t2);
//		
//		String xpath3= "//td[@data-dojo-attach-point='containerNode,textDirNode']";		
//		List<WebElement> t3 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath3));
		
		String xpath1= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
		WebElement t1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1));
		WebUtility.accessWebUtility().clickElement(t1);
		String xpath2 = "//tr[@data-dojo-attach-point='focusNode']//td[2]";
		List<WebElement> t2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath2));
		
		
		Browser.getBrowserInstance().delay(2);
		
		String UserInResource = "" ;
		for (WebElement objSpan : t2) {
			System.out.println("Element "+ objSpan.getText());
			UserInResource = UserInResource + objSpan.getText()+",";					
		}

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		Navigator.navigateTo("Accounts");	
		//UserInResource = "admin";
		if(UserInResource.contains("admin") && UserInResource.contains("user1") && !UserInResource.contains("user2")) {
			TLM.accessTLM().addReport("Only admin users are exist in dropdown",1);
	
		}
		else {
			TLM.accessTLM().addReport("Only admin users are exist in dropdown",0);
		}
		System.out.println(" Final list of User"  + UserInResource );
		String[] UserInResource1 = UserInResource.split(",");
		for (int i = 0 ; i< UserInResource1.length; i++) {
			if(UserInResource1.equals("null")) continue;
			Browser.getBrowserInstance().delay(3);
					
			WebElement e = Accounts.accessAccounts().getRoles(UserInResource1[i],2);
			if(e.getText().contains("System Administrator") && e.getText().contains("Test Plans Manager") 
					&& e.getText().contains("Baton Viewer") && e.getText().contains("User")) {
				System.out.println("Checked");
				TLM.accessTLM().addReport("[REPORT | Testcase] : All the Smart Folders will be shown irrespective of whether their user is deleted or not. "
						+ "Only users with 'Admin' role will be visible in the dropdown.",1);
			}
			else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : All the Smart Folders will be shown irrespective of whether their user is deleted or not. "
						+ "Only users with 'Admin' role will be visible in the dropdown.",0);
			}
			
		}
		
				
	}
		
	
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}

	public static void createUserInGroup(String user, String rights) {
		/* Register user  */
		String userName = user;
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", userName);
		map.put("Login ID *", userName);
		map.put("Password *", userName);		
		map.put("Confirm Password *",userName);		
		Accounts.accessAccounts().registerUser(map, 1);
				
		/* Give Admin rights to assign all roles */
		Accounts.accessAccounts().clickOnUserLoginID(userName);
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", userName);		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", userName);		
		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		if(rights.contains("admin_rights")) {
			Role.put("Test Plans Manager", "yes");
			Role.put("System Administrator", "yes");
		}
		
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");	
	}

		

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		String [] account = {"user1","user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		/**Delete the smartfolder created above*/
		try {
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_UGU92");
		} catch (Exception e) {

		}
		
		
     }
}
