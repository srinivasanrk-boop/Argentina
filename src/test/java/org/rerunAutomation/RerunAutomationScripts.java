package org.rerunAutomation;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RerunAutomationScripts implements IRetryAnalyzer {

	private int min = 0;
	private static int max = 2;
	
	public boolean retry(ITestResult result) {
	if (min < max) {
		min++;
		return true;
		
	}
		
		return false;
	}
	
	
	
	

}
