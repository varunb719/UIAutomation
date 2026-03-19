package com.interra.baton.controller;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


import org.codehaus.jackson.map.ObjectMapper;

import com.interra.baton.library.sustainableLib.Browser;

public class GetIDwithPriority {
	List<String> getidpriority = new ArrayList<String>();
	
	//D:\\OTT\\AutomatedOTTSuite\\target\\classes\\com\\interra\\ott\\testcaseSuite";	
	
	public static HashMap<String,HashMap<String, String>> getFolderName(String Path) {
		HashMap<String,HashMap<String, String>> comp = new HashMap<>();
		File f = new File(Path);
		if(f.isDirectory()) {
			File[] filesList = f.listFiles();
			HashMap<String, String> x = new HashMap<>();
			for (File file : filesList) {
				if (file.isDirectory()) {
			        try {
			        	if(!file.getAbsolutePath().contains("Temp"))
			        		x = getpiroitywithtestcase(file.getAbsolutePath());
					} catch (IllegalArgumentException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (IllegalAccessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (NoSuchFieldException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (SecurityException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			        comp.put(file.getName()+"_"+(x.keySet().size()), x);
			    }
			}
		}
		return comp;
	}
	
	public static HashMap<String, String> getpiroitywithtestcase(String FilePath) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
		File f = new File(FilePath);
		Browser objBrowser = Browser.getBrowserInstance();
		File[] filesList = f.listFiles();
		HashMap<String,String> map = new HashMap<>();
		for (File testcase : filesList) {
			String newtestcase = testcase.getName().replace(".java", "");
			if(!newtestcase.equals("Base_State")) {
				String pathClass = "com.interra.baton.testcaseSuite" +"." + f.getName() + "." + newtestcase;
				Class<?> clazz;
				Object tcObj  = null;
				try {
					
					clazz = Class.forName(pathClass);
					Constructor<?> ctor = clazz.getConstructor(Browser.class);
					tcObj = ctor.newInstance(new Object[] { objBrowser});
					
				} catch (Exception e) {
					System.out.println(pathClass);
					e.printStackTrace();
				}
				String value = null;
				try {
					if(tcObj.getClass().getName() != null) {
						value = tcObj.getClass().getField("attributeMap").get(tcObj).toString();
						value = value.substring(1, value.length()-1);           //remove curly brackets
						value = value.replaceAll("\"", "");
						value = value.replaceAll("\n", "");
						String[] keyValuePairs = value.split(",");              //split the string to creat key-value pairs
						String priority = null;
						String[] testcasesIDArr = null;
						for(String pair : keyValuePairs)                        //iterate over the pairs
						{
						    String[] entry = pair.split("="); 
						    if(entry[0].trim().equals("PRIORITY")) {
					    		priority = entry[1].trim();          //add them to the hashmap and trim whitespaces
					    		break;
						    }
						}
						Pattern pattern = Pattern.compile("(.*)TESTCASE_ID=(.*)", Pattern.CASE_INSENSITIVE);
					    Matcher matcher = pattern.matcher(value);
					    boolean matchFound = matcher.matches();
					    if(!matchFound) {
					      System.out.println("Match not found for testcase: "+ newtestcase);
					    }
					    String xy = matcher.group(2);
					    testcasesIDArr = xy.split(",");
						for (String testcaseName : testcasesIDArr){
						     map.put(testcaseName, priority);
				    	}
					}
				}
				catch(Exception e) {
					
				}
			}
			
		}
//		System.out.println(map.toString());
		return map;
	}
	
	public static void main(String[] args) {
		String jsonPath = null;
//		System.out.println(args[0]);
//		String Path = args[0];
		Map<String,HashMap<String, String>> idandPriorityMap =  new HashMap<>();
		String Path = System.getProperty("user.dir")+"/src/main/java/com/interra/baton/testcaseSuite";
		idandPriorityMap = getFolderName(Path);
		System.out.println(idandPriorityMap);
		String json = "";
		try {
			json = new ObjectMapper().writeValueAsString(idandPriorityMap);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(json);
		try {
			jsonPath = System.getProperty("user.dir")+"/id_priority.json";
			FileWriter fw = new FileWriter(new File(System.getProperty("user.dir")+"/id_priority.json"));//D:/OTT/AutomatedOTTSuite/
			fw.write(json);
			fw.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String pythonfile =  System.getProperty("user.dir")+"/DumpidinExcel.py";
		System.out.println(pythonfile);
		String command = "python "+pythonfile;
		try {
			Process p = Runtime.getRuntime().exec(command);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
