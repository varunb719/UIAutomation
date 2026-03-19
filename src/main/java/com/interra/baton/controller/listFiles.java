package com.interra.baton.controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class listFiles {

	
	public static void printtofile(String testcase)
	{
		try(FileWriter fw = new FileWriter("listofcases.txt", true);
				
			    BufferedWriter bw = new BufferedWriter(fw);
			    PrintWriter out = new PrintWriter(bw))
			{
			    out.println(testcase.replace("}", ""));
			} catch (IOException e) {
			    //exception handling left as an exercise for the reader
			}
	}
	
	
	public static void printModule(String module, String testcase)
	{
		try(FileWriter fw = new FileWriter(module+".txt");
				
			    BufferedWriter bw = new BufferedWriter(fw);
			    PrintWriter out = new PrintWriter(bw))
			{
			    out.println(testcase.replace("}", "").replace(",","\n").replace(" ",""));
			} catch (IOException e) {
			    //exception handling left as an exercise for the reader
			}
	}
}
