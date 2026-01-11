package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener
{
	
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	String repName;

	public void onStart(ITestContext testContext) {
				
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName ="Test-Report-"+ timeStamp + ".html";
		
		sparkReporter = new ExtentSparkReporter(".\\reports\\"+ repName);//Location of the report
		sparkReporter.config().setDocumentTitle("OpenCart Automation Report");//Title of the report
		sparkReporter.config().setReportName("OpenCart Functional Testing"); //Name of the report
		sparkReporter.config().setTheme(Theme.DARK);// theme of the report
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Application", "OpenCart");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("User Name","Cebisa");
		
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating", os);
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String>includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty())
		{
			extent.setSystemInfo("Groups", includedGroups.toString());
		}	

		
	}
	

	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());//create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());// to display groups in report
		test.log(Status.PASS, result.getName()+ " got successfully executed");//update status pass
		
	}
	
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());//create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL,result.getName()+" not successfully executed");//update status fail
		test.log(Status.INFO,result.getThrowable().getMessage());
		
		try
		{
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch(IOException e1)
		{
			e1.printStackTrace();
		}
		
	}
	
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());//create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP,result.getName()+" got skipped");//update status skip	
		test.log(Status.INFO,result.getThrowable().getMessage());
	  }
	

	 public void onFinish(ITestContext testContext) {
		 extent.flush();
		 
		 String pathOfExtentReport=System.getProperty("user.dir")+"\\reports\\"+repName;
			File extentReport=new File(pathOfExtentReport);
		 
		 try
			{
				Desktop.getDesktop().browse(extentReport.toURI());//open the report on browser automatically				
			}
			catch(IOException e1)
			{
				e1.printStackTrace();
			}
		  }
	
}
