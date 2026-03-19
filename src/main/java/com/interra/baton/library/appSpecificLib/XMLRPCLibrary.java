package com.interra.baton.library.appSpecificLib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;

import com.google.gson.Gson;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;

public class XMLRPCLibrary {

	private static volatile XMLRPCLibrary objXMLRPCLibrary = null;
	public int varAPIStepMark;
	private XmlRpcClient AdminBaton;

	public static XMLRPCLibrary accessXMLRPCLibrary() {
		if (null == objXMLRPCLibrary) {
			synchronized (XMLRPCLibrary.class) {
				if (null == objXMLRPCLibrary) {
					objXMLRPCLibrary = new XMLRPCLibrary();
				}
			}
		}
		return objXMLRPCLibrary;
	}

	public String copyTestplan(String testplan) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector<Comparable> para = new Vector<Comparable>();
		para.addElement("Global Test Plan With all check enable");
		para.addElement("Copied Global Test Plan");
		try {
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if (object.toString().equals("true")) {
				TLM.accessTLM().addReport("Testplan get copy.", Boolean.parseBoolean((String) object));
			} else {
				TLM.accessTLM().addReport("Testplan get copy.", Boolean.parseBoolean((String) object));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return testplan;
	}

	public void removeAllContentLocations() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		// Remove All Content Location
		try {
			AdminBaton.execute("Setup.ContentLocations.removeAll", new Vector<Comparable>());
		} catch (Exception e) {
			System.out.println("No content location is registered");
		}
	}

	public void registerSharedContentLocation() {
		/** Register Shared Stream Content Location. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		/** Shared storage Location. */
		JSONObject obj = new JSONObject();
		obj.put("locName", "SharedLocation");
		obj.put("login", Configuration.accessConfiguration().getSharedLocationUserName());
		obj.put("password", Configuration.accessConfiguration().getSharedLocationPassword());
		obj.put("location", new File(Configuration.accessConfiguration().getSharedLocation()).toString());
		Vector<Comparable> SharedStream = new Vector<Comparable>();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
			} else {
				SharedStream = new Vector<Comparable>();
				obj = new JSONObject();
				obj.put("locName", "Data1TestStreams");
				obj.put("location", new File(Configuration.accessConfiguration().getSharedLocation()).toString());
				SharedStream.addElement("san");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void registerFTPContentLocation() {
		/** Register Shared Stream Content Location. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		/** Shared storage Location. */
		JSONObject obj = new JSONObject();
		obj = new JSONObject();
		obj.put("locName", "FTPLocation");
		obj.put("login", Configuration.accessConfiguration().getFTPLocationUserName());
		obj.put("password", Configuration.accessConfiguration().getFTPLocationPassword());
		obj.put("address", new File(Configuration.accessConfiguration().getFTPLocation()).toString());
		obj.put("servertype", "Standard");
		obj.put("port", "21");
		Vector<Comparable> SharedStream = new Vector<Comparable>();
		SharedStream.addElement("ftp");
		SharedStream.addElement(obj.toJSONString());
		try {
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	public void importAllDefaultTestPlans() {
//
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try {
//			AdminBaton.execute("Planner.TestPlans.removeAll", new Vector<>());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		String Path = SuiteUtility.accessSuiteUtility().getResourcePath() + "testplans" + File.separator + "default";
//		System.out.println("The resource folder path is: " + Path);
//		File file1 = new File(Path);
//		if (file1.isDirectory()) {
//			for (String Testplan : file1.list()) {
//				Vector<Comparable> importtestplan = new Vector<Comparable>();
//				FileReader testplanFile = null;
//				try {
//					testplanFile = new FileReader(Path + "/" + Testplan);
//					File file = new File(testplanFile.toString());
//					String testPlanData = readFile(Path + "/" + Testplan);
//					try {
//						importtestplan.addElement(testPlanData);
//						AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
//					} catch (Exception e) {
//						e.printStackTrace();
//					}
//					importtestplan.clear();
//					try {
//						testplanFile.close();
//					} catch (Exception e) {
//						e.printStackTrace();
//					}
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		}
//
//	}

//	public void registerLocalLocation() {
//		/** Register Shared Stream Content Location. */
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//
//		/** Shared storage Location. */
//		JSONObject obj = new JSONObject();
//		obj.put("locName", "LocalLoc");
//		obj.put("location", new File(Configuration.accessConfiguration().getLocalLocation()).toString());
//		Vector<Comparable> SharedStream = new Vector<Comparable>();
//		SharedStream.addElement("Local");
//		SharedStream.addElement(obj.toJSONString());
//		try {
//			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
//				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
//			} else {
//				SharedStream = new Vector<Comparable>();
//				obj = new JSONObject();
//				obj.put("locName", "Data1TestStreams");
//				obj.put("location", new File(Configuration.accessConfiguration().getSharedLocation()).toString());
//				SharedStream.addElement("san");
//				SharedStream.addElement(obj.toJSONString());
//				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

//	public void importTestPlan(String testplanname) {
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		String Path = SuiteUtility.accessSuiteUtility().getResourcePath() + "testplans" + File.separator + testplanname;
//		File file1 = new File(Path);
//		if (file1.isFile()) {
//			Vector<Comparable> importtestplan = new Vector<Comparable>();
//			FileReader testplanFile = null;
//			try {
//				testplanFile = new FileReader(Path);
//				File file = new File(testplanFile.toString());
//				String testPlanData = readFile(Path);
//				try {
//					importtestplan.addElement(testPlanData);
//					AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//				importtestplan.clear();
//				try {
//					testplanFile.close();
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		}
//
//	}

	public String readFile(String file) {

		File fileHandle = new File(file);
		Scanner scanner = null;
		String data = "";
		try {
			scanner = new Scanner(fileHandle);
			while (scanner.hasNext()) {
				data = data + scanner.nextLine().trim();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return data;
	}

//	public void registerLocalChecker() {
//		String ip = SuiteUtility.accessSuiteUtility().getIpAsString();
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector<Comparable> Checker = new Vector<Comparable>();
//		Checker.addElement(ip);
//		Checker.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
//		try {
//			AdminBaton.execute("Setup.Checkers.register", Checker);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

//	public void registerRemoteChecker() {
//		String ip = Configuration.accessConfiguration().getRemoteChecker();
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector<Comparable> Checker = new Vector<Comparable>();
//		Checker.addElement(Configuration.accessConfiguration().getRemoteChecker());
//		Checker.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
//		try {
//			AdminBaton.execute("Setup.Checkers.register", Checker);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	public void profileFile(String filepath) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<Comparable> parameters = new Vector<Comparable>();
		parameters.addElement(filepath);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void deleteAllProfiles() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<Comparable> parameters = new Vector<Comparable>();
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getBatonUptime() {
		String uptime = "GIG";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<Comparable> parameters = new Vector<Comparable>();
		try {
			uptime = (String) AdminBaton.execute("upTime", parameters);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		return uptime;
	}

//	public void makeLocalCheckerSecondary() {
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector<Comparable> parameters = new Vector<Comparable>();
//		parameters.addElement(Configuration.accessConfiguration().getLocalChecker());
//		try {
//			AdminBaton.execute("Setup.Checkers.makeSecondaryChecker", parameters);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

//	public void registerChecker() {
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector<Comparable> parameters = new Vector<Comparable>();
//		parameters.addElement(Configuration.accessConfiguration().getLocalChecker().split("@")[0]);
//		parameters.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
//		try {
//			AdminBaton.execute("Setup.Checkers.register", parameters);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

//	public void makeLocalCheckerPrimary() {
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector<Comparable> parameters = new Vector<Comparable>();
//		parameters.addElement(Configuration.accessConfiguration().getLocalChecker());
//		try {
//			AdminBaton.execute("Setup.Checkers.makePrimaryChecker", parameters);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	public Hashtable getTestPlanInfo(String testPlanName) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<Comparable> parameters = new Vector<Comparable>();
		Hashtable result = null;
		parameters.addElement(testPlanName);
		try {
			result = (Hashtable) AdminBaton.execute("Planner.TestPlans.testPlanInfo", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/***
	 * 
	 * @param cores
	 *            to be set in cores per task
	 * @param checker
	 *            name of the checker to be modified
	 * @return true or false
	 */
	public Boolean setCoresPerTask(int cores, String checker) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<Comparable> parameters = new Vector<Comparable>();
		Boolean result = null;
		parameters.addElement(cores);
		parameters.addElement(checker);

		try {
			result = (Boolean) AdminBaton.execute("Setup.Checkers.setCorePerTask", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/***
	 * 
	 * @param cores
	 *            to be set in Allowed Cores Limit
	 * @param checker
	 *            name of the checker to be modified
	 * @return true or false
	 */
	public Boolean setAllowedCoresLimit(int cores, String checker) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<Comparable> parameters = new Vector<Comparable>();
		Boolean result = null;
		parameters.addElement(cores);
		parameters.addElement(checker);

		try {
			result = (Boolean) AdminBaton.execute("Setup.Checkers.setAllowedCoresLimit", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/***
	 * This API is used get list of all report template
	 * 
	 * @return list of all report template in string form
	 */
	public String getlistofReport() {
		String report = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			report = (String) AdminBaton.execute("Setup.Settings.ReportSettings.getReportTemplateList",
					new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return report;
	}

	public Vector getAllContentLocation() {
		Vector<String> content_location = new Vector<String>();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			content_location = (Vector) AdminBaton.execute("Setup.ContentLocations.contents", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return content_location;
	}

	/**
	 * API to remove all the checkers registered. returns true if successful
	 * else fail.
	 * 
	 * @author gauravchhabra
	 */
	public boolean removeAllChecker() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector Checker = new Vector();
		boolean flag = false;
		try {
			flag = (Boolean) AdminBaton.execute("Setup.Checkers.removeAll", Checker);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * API removes only local checker if registered.
	 * 
	 * @param IPAddress
	 *            : IP Address of local machine.
	 * @param port
	 *            : Port of the registered local checker. Generally, 9000
	 * @return true/false depending if checker has been successfully removed.
	 * @author gauravchhabra
	 */
	public boolean removeLocalChecker(String IPAddress, String port) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector Checker = new Vector();
		Checker.addElement(IPAddress);
		Checker.addElement(port);
		boolean flag = false;
		try {
			flag = (Boolean) AdminBaton.execute("Setup.Checkers.remove", Checker);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

//	public void uploadlicense() throws UnsupportedEncodingException {
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		String FilePath = SuiteUtility.accessSuiteUtility().getResourcePath() + "/doc/interrad.lic";
//		String str = "";
//		File licensefile = new File(FilePath);
//		FileInputStream fis = null;
//		try {
//			fis = new FileInputStream(licensefile);
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		}
//		byte[] data = new byte[(int) licensefile.length()];
//		try {
//			fis.read(data);
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//		try {
//			fis.close();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//
//		try {
//			str = new String(data, "UTF-8");
//		} catch (UnsupportedEncodingException e) {
//			e.printStackTrace();
//		}
//		Vector<String> License = new Vector<String>();
//		License.add(str);
//		try {
//			AdminBaton.execute("uploadVMLicense", License);
//		}
//
//		catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	public Object checkBatonInstallation(int minuteTowait) {
		// TODO Auto-generated method stub
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object reportObject = "false";
		int count = 0;
		while (count < minuteTowait) {
			try {
				reportObject = AdminBaton.execute("installationIsComplete", new Vector());
				TLM.accessTLM().addReport("If Baton installation completed successfully >>> " + reportObject.toString(), 1);
				if (reportObject.toString().equals("true")) {
					break;
				} else {
					TLM.accessTLM().addReport("Going To wait for 1 Minute", 1);
					Thread.sleep(60000);
					count++;
				}
			} catch (Exception e) {
				reportObject = "false";
				TLM.accessTLM().addReport("Exception is coming while checking Baton is installed or not. >> " + e.getMessage(), 1);
				e.printStackTrace();
				return reportObject;
			}
		}
		return reportObject;

	}
}
