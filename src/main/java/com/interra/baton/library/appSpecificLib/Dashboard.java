package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.PostgresUtil;
import com.interra.baton.library.sustainableLib.Table;

public class Dashboard {

	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private XmlRpcClient AdminBaton;
	private static Dashboard accessOthers = null;

	// Class constructor declared here
	private Dashboard() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static Dashboard accessDashBoards() {
		if (accessOthers == null) {
			synchronized (Dashboard.class) {
				if (accessOthers == null) {
					accessOthers = new Dashboard();
				}
			}
		}
		return accessOthers;
	}

	public void ClickOnBatonHealthIcon() {
		WebElement wb = ElementParser.accessParser().processElementAsForm("TOP_HEADER").getElementObj();

		for (WebElement elem : wb.findElements(By.tagName("span"))) {
			System.out.println(elem.getAttribute("title"));
			if (elem.getAttribute("title") != null
					&& elem.getAttribute("title").equalsIgnoreCase("Open Baton Diagnostics")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Baton Health Icon!!.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
	}

	/***********************************************************************************
	 * This API is used to go to the Baton Health page and its subtab.
	 * 
	 * @param subtab
	 *            : name of the subtab to be moved on.
	 ***********************************************************************************/
	public int goToBatonHealthPage(String subtab) {

		this.objBrowser.objTLM.addReport("MESS : Home | This API is used to go to the Baton health page subtab .... ",
				1);

		ClickOnBatonHealthIcon();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");
		
		WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='Baton Health']"));
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Baton Health tab!!.", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(elm), 1);
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		// To click on the subtab.
		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", form)) {
			if (elem.getText().contains(subtab)) {
				elem.click();
				flag = 1;
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(5);
		
		return flag;
	}

	public TreeMap<String, TreeMap<String, String>> getBatonHealthTabsData(String Tabname) {

		TreeMap<String, TreeMap<String, String>> data = new TreeMap<>();
		goToBatonHealthPage(Tabname);
		
		this.objBrowser.objTLM.addReport("MESS : Home | This API is used to go to the Baton health page subtab and get all its data .... ",1);

		if (Tabname.equals("Verification Manager")) {
			int name_col = 0;
			int IPaddress = 0;
			int Type = 0;
			int Status = 0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBOARD_VMCONTENT_NEW").getElementObj())) {
				try {
					Table objTable = new Table(elem);
					name_col = objTable.getColIdxOfHeader("Name");
					IPaddress = objTable.getColIdxOfHeader("IP Address");
					Type = objTable.getColIdxOfHeader("Type");
					Status = objTable.getColIdxOfHeader("Status");
//					if(name_col != 0  && IPaddress != 0  && Status != 0  && Type != 0  ) {
//						name_col = name_col + 1;
//						IPaddress = IPaddress + 1;
//						Status = Status + 1;
//						Type = Type + 1;
//						
//					}
					
					if (IPaddress > 0) {
						break;
					}
				} catch (Exception e) {
				}
			}
			String key = null;
		 for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBOARD_VMCONTENT_NEW").getElementObj())) {
				TreeMap<String, String> innerdata = new TreeMap<>();
				try {
					Table objTable = new Table(elemObj);
					int rowCount = objTable.getRowCount();
					System.out.println(objTable.getCellInstance(0, name_col).getText());
					for(int i=1;i<rowCount;i++){
						System.out.println(objTable.getCellInstance(i, name_col).getText());
						System.out.println(objTable.getCellInstance(i, Type).getText());
						System.out.println(objTable.getCellInstance(i, Status).getText());
			
					
						
					if (!objTable.getCellInstance(i, name_col).getText().equals("")&& !objTable.getCellInstance(i, name_col).getText().equals("Name")) {
						key = objTable.getCellInstance(i, IPaddress).getText();
						innerdata.put("Name", objTable.getCellInstance(i, name_col).getText());
						innerdata.put("Type", objTable.getCellInstance(i, Type).getText());
						innerdata.put("Status", objTable.getCellInstance(i, Status).getText());
						
					}
					}

					data.put(key, innerdata);

				} catch (Exception e) {
				
				}
				}
			return data;
			}
		if (Tabname.equals("Content Location Connectivity")) {
			int Checkerserver = 0;
			int ContentLocation = 0;
			int Connected = 0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_CONTENTLOCATIONCONTENT").getElementObj())) {
				try {
					Table objTable = new Table(elem);
					Checkerserver = objTable.getColIdxOfHeader("Checker Server");
					ContentLocation = objTable.getColIdxOfHeader("Content Location");
					Connected = objTable.getColIdxOfHeader("Connected");
					if (Connected > 0) {
						break;
					}
				} catch (Exception e) {
				}
			}
			String key = "null";
			TreeMap<String, String> innerdata = null;
		 for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_CONTENTLOCATIONCONTENT").getElementObj())) {
				
				try {
					Table objTable = new Table(elemObj);
					if (!objTable.getCellInstance(0, Checkerserver).getText().equals("")&& !objTable.getCellInstance(0, Checkerserver).getText().equals("Checker Server")) {
						String newKey = objTable.getCellInstance(0, Checkerserver).getText();
						if(key.equals(newKey)){
							innerdata.put( objTable.getCellInstance(0, ContentLocation).getText(),  objTable.getCellInstance(0, Connected).findElement(By.tagName("div")).getAttribute("class"));
							}
						if(!key.equals(newKey)){
							if(!key.equals("null"))
								data.put(key, innerdata);
							innerdata = new TreeMap<String, String>();
							key = newKey;
							innerdata.put( objTable.getCellInstance(0, ContentLocation).getText(),  objTable.getCellInstance(0, Connected).findElement(By.tagName("div")).getAttribute("class"));
							
						}
					}
				} catch (Exception e) {
				
				}
				
				}
		 if(key != null)
				data.put(key, innerdata); 
			return data;
			}
		if (Tabname.equals("Checker Server")) {
			int CheckerServer = 0;
			int Connected = 0;
			int Type = 0;
			int ready = 0;
			int State = 0;
			int taskrunning = 0;
			int Cores = 0;
			int Platform = 0;
			int version = 0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_CHECKERCONTENT").getElementObj())) {
				try {
					Table objTable = new Table(elem);
					CheckerServer = objTable.getColIdxOfHeader("Checker Server");
					Connected = objTable.getColIdxOfHeader("Connected");
					Type = objTable.getColIdxOfHeader("Type");
					ready = objTable.getColIdxOfHeader("Ready");
					State = objTable.getColIdxOfHeader("State");
					taskrunning = objTable.getColIdxOfHeader("Tasks Running");
					Cores = objTable.getColIdxOfHeader("Cores( Total, Enabled, In Use)");
					Platform = objTable.getColIdxOfHeader("Platform");
					version = objTable.getColIdxOfHeader("Version");
					if (Platform > 0) {
						break;
					}
				} catch (Exception e) {
				}
			}
			String key = null;
		 for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_CHECKERCONTENT").getElementObj())) {
				TreeMap<String, String> innerdata = new TreeMap<>();
				try {
					Table objTable = new Table(elemObj);
					System.out.println(objTable.getCellInstance(0, CheckerServer).getText());
					if (!objTable.getCellInstance(0, CheckerServer).getText().equals("")&& !objTable.getCellInstance(0, CheckerServer).getText().equals("Checker Server")) {
						key = objTable.getCellInstance(0, CheckerServer).getText().split("\\(")[1].split("@")[0];
						innerdata.put("Name", objTable.getCellInstance(0, CheckerServer).getText());
						innerdata.put("Connected", objTable.getCellInstance(0, Connected).findElement(By.tagName("img")).getAttribute("src"));
						innerdata.put("Type", objTable.getCellInstance(0, Type).getText());
						innerdata.put("Ready", objTable.getCellInstance(0, ready).findElement(By.tagName("img")).getAttribute("src"));
						innerdata.put("State", objTable.getCellInstance(0, State).getText());
						innerdata.put("Cores", objTable.getCellInstance(0, Cores).getText());
						innerdata.put("Platform", objTable.getCellInstance(0, Platform).getText());
						innerdata.put("TaskRunning", objTable.getCellInstance(0, taskrunning).getText());
						innerdata.put("version", objTable.getCellInstance(0, version).getText());
					}

					data.put(key, innerdata);

				} catch (Exception e) {
				
				}
				}
			return data;
			}
		if (Tabname.equals("Resource Usage")) {
			int name = 0;
			int installationdrive = 0;
			int totalspace = 0;
			int freespaceGB = 0;
			int freespace = 0;
			int totalmemory	 = 0;
			int freememoryMB = 0;
			int freememory = 0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_RESOURCEUSAGE").getElementObj())) {
				try {
					Table objTable = new Table(elem);
					name = objTable.getColIdxOfHeader("Name");
					installationdrive = objTable.getColIdxOfHeader("Installation Drive");
					totalspace = objTable.getColIdxOfHeader("Total Space (GB)");
					freespaceGB = objTable.getColIdxOfHeader("Free Space (GB)");
					freespace = objTable.getColIdxOfHeader("Free Space (%)");
					totalmemory = objTable.getColIdxOfHeader("Total Memory (MB)");
					freememoryMB = objTable.getColIdxOfHeader("Free Memory (MB)");
					freememory = objTable.getColIdxOfHeader("Free Memory (%)");
					if (totalmemory > 0) {
						break;
					}
				} catch (Exception e) {
				}
			}
			String key = null;
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_RESOURCEUSAGE").getElementObj())) {
				TreeMap<String, String> innerdata = new TreeMap<>();
				try {
					Table objTable = new Table(elemObj);
					int row = objTable.getRowCount();
					for(int i = 1;i<=row;i++){
					System.out.println(objTable.getCellInstance(0, name).getText());
						key = objTable.getCellInstance(i, name).getText();
						innerdata.put("Installation Drive", objTable.getCellInstance(i, installationdrive).getText());
						innerdata.put("Total Space (GB)", objTable.getCellInstance(i, totalspace).getText());
						innerdata.put("Free Space (GB)", objTable.getCellInstance(i, freespaceGB).getText());
						innerdata.put("Free Space (%)", objTable.getCellInstance(i, freespace).getText());
						innerdata.put("Total Memory (MB)", objTable.getCellInstance(i, totalmemory).getText());
						innerdata.put("Free Memory (MB)", objTable.getCellInstance(i, freememoryMB).getText());
						innerdata.put("Free Memory (%)", objTable.getCellInstance(i, freememory).getText());

					data.put(key, innerdata);

				}
				}catch (Exception e) {
				
				}
				}
			return data;
			}
		if (Tabname.equals("Runtime Information")) {
			int flag =0;
			TreeMap<String, String> innerdata = new TreeMap<>();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_RUNTIMEINFO").getElementObj())) {
				
					for(WebElement rows: ElementParser.accessParser().getListOfElements("tr",elem)){
						String key = null;
						String value = null;
						flag = 0;
						for(WebElement childs : ElementParser.accessParser().getListOfChildElements(rows)){
							if(flag==0 && childs.getText()!=null){
								key = childs.getText();
								flag++;
								continue;
							}
							if(flag==1){
								value = childs.getText();
							}
							
						}
						innerdata.put(key, value);
					}

				}
			data.put("System Level Information", innerdata);
			return data;
				}
		
		if (Tabname.equals("Database")) {
			int name = 0;
			int location = 0;
			int size = 0;
			
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_DATABASE").getElementObj())) {
				try {
					Table objTable = new Table(elem);
					name = objTable.getColIdxOfHeader("Name");
					location = objTable.getColIdxOfHeader("Location");
					size = objTable.getColIdxOfHeader("Size");
					if (size > 0) {
						break;
					}
				} catch (Exception e) {
				}
			}
			String key = null;
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("DASHBORAD_DATABASE").getElementObj())) {
				TreeMap<String, String> innerdata = new TreeMap<>();
				try {
					Table objTable = new Table(elemObj);
					if (!objTable.getCellInstance(0, name).getText().equals("")&& !objTable.getCellInstance(0, name).getText().equals("Name")) {
					System.out.println(objTable.getCellInstance(0, name).getText());
					
						key = objTable.getCellInstance(0, name).getText();
						innerdata.put("Location", objTable.getCellInstance(0, location).getText());
						innerdata.put("Size", objTable.getCellInstance(0, size).getText());
				}
					System.out.println(data);
					data.put(key, innerdata);
				}catch (Exception e) {
				
				}
				}
			return data;
			}
		if (Tabname.equals("License")) {
			int flag = 0;
			int message = 0;
			
				for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("DASHBORAD_LICENSE").getElementObj())) {
					
						for(WebElement rows: ElementParser.accessParser().getListOfElements("tr",elem)){
							TreeMap<String, String> innerdata = new TreeMap<>();
							if(!rows.getText().contains("Name")){
								String key = null;
							String value = null;
							String severity = null;
							flag = 0;
							for(WebElement childs : ElementParser.accessParser().getListOfChildElements(rows)){
								if(flag==0 && childs.getText()!=null){
									key = childs.getText();
									flag++;
									continue;
								}
								if(flag==1){
									value = childs.getText();
									flag++;
									continue;
								}
								if(flag==2){
									severity =rows.findElement(By.tagName("div")).getAttribute("title");
								}
							}
							innerdata.put("Message", value);
							innerdata.put("Severity", severity);
							data.put(key, innerdata);
						}
						}
						
					}
				
				return data;
			}
				
		return data;
		
		}

	public ArrayList<String> gettextfromSystemHealthSummary(String tab){
		
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");
		
		if(!(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@aria-expanded='true']//span[not(@*)]")).getText().contains(tab))){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on "+tab, 1, "EQ",
					SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(tab), 1);
		}	
		Browser.getBrowserInstance().delay(5);
		List<WebElement> form = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@aria-expanded='true']"));
		ArrayList<String> list = new ArrayList<String>();
		for (WebElement elm : form) {
			list.add(elm.getText());
		}
		return list;
	}
	
	public ArrayList<String> gettextfromBatonHealth(){

		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}

//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");

		List<WebElement> form = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[contains(@class,'health-simple-table')]//tr"));
		ArrayList<String> list = new ArrayList<String>();
		for (WebElement elm : form) {
			list.add(elm.getText());
		}
		return list;
	}
	
	public ArrayList<String> gettextfromBatonHealthTabData(){

		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}

//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");

		List<WebElement> form = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[contains(@class,'health-simple-table')]//td"));
		ArrayList<String> list = new ArrayList<String>();
		for (WebElement elm : form) {
			list.add(elm.getText());
		}
		return list;
		
		}
	public HashMap<String,ArrayList<String>> getBatonHealthDetailByColumns(){
		List<WebElement> key = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[contains(@class,'health-simple-table')]//th"));
		List<WebElement> value = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[contains(@class,'health-simple-table')]//td"));
		HashMap<String,ArrayList<String>> Data = new HashMap<>();
		ArrayList<String> valuelist = new ArrayList<>();
		for (WebElement elm : value) {
			valuelist.add(elm.getText());
		}
		ArrayList<String> keylist = new ArrayList<>();
		for (WebElement elm1 : key) {
			keylist.add(elm1.getText());
		}
		ArrayList<ArrayList<String>> list=new ArrayList<>();
		for(int count=0;count<key.size();count++)
			list.add(new ArrayList<>());
		for(int i = 0; i<valuelist.size();i+=key.size()){
			for(int j=0;j<key.size();j++){
				list.get(j).add(valuelist.get(i+j));
			}
		}
		for(int i=0;i<key.size();i++)
			Data.put(keylist.get(i),list.get(i));
		
		return Data;
}	
	
	public void removeTCPAlertsMessagesFromDatabase() {
	    String query = "DELETE FROM alerts_dashboardalert WHERE type = 'TCPPendingMessages'";
	    try {
	        Object rowsaffected = PostgresUtil.accessPostgresUtil().runQuery(query);
	        this.objBrowser.objTLM
	            .addReport(" [SmartFolder] : Rows successfully deleted. Number of rows deleted >> "
	                    + rowsaffected.toString(), 1, "EQ", 1, 1);
	    } catch (Exception e1) {
	        this.objBrowser.objTLM
	            .addReport(" [SmartFolder] : Exception occurred while deleting TCP pending messages",
	                    1, "EQ", 0, 1);
	    }
	}

	
	
	
	
	
}

