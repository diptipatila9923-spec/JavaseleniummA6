package org.testNGFramework;

import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.slf4j.helpers.Reporter;

import zmq.ZError.IOException;

public class MyListener implements ITestListener {
 @Override
 public void onTestStart(ItestResult)
 {
	 Reporter.log("[TestCase" +result.getName()+ "has started]",true);
 }
 
 @Override
 public void onTestSuccess(ItestResult)
 {
	 Reporter.log("[TestCase" +result.getName()+ "has successfullyexecuted]",true);
 }
 
 @Override
 public void onTestFailure(ItestResult)
 {
	 Reporter.log("[TestCase "+result.getName()+"has failed"]");
	 String ldt = LocalDateTime.now().toString();
	 String dateTime = ldt.replaceAll(":", "-");
	 
	 TakesScreenshot ts = (TakeScreenshot)driver;
	 File src = ts.getScreenshotAs(OutputType.FILE);
	 File dest= new File("./Errorshots/"+result.getName()+dateTime+".png); 
	try {
		FileHandler.copy(src, dest);
	}
	 catch(IOException e)
	 {
		 e.printStackTrace();
	 }
			 TTestListener.super.onTestfailure(result);
 }
 
 
 @override
 public void onTestSkipped(Itestresult result)
 {
	 Reporter.log("[TestCase "+result.getName()+ "has skipped]",true);
 }
 
 @override
 public void onTestfailedButWithinSuccessPercentage(ITestResult result)
 {
	 
 }
}
