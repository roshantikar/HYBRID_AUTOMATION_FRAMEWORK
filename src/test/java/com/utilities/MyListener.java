package com.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Case Exucation Started "+ result.getName());
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(" Test Case Pass"+ result.getName());
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(" Test Case fail"+ result.getName());
		try {
		ScreenShots.getInstance(result.getName());
	}catch (Exception e) {
		e.printStackTrace();
	}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(" Test Case Skip"+ result.getName());
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println(" Test Suite execut Started");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Suite execut Completed ");
		
	}

}
