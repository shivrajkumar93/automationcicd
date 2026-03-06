package orangehrm.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject()
	{
		String pathForReport= System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter report= new ExtentSparkReporter(pathForReport);
		report.config().setReportName("web automation result");
		report.config().setDocumentTitle("TestResult");

		ExtentReports extent= new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("Tester", "Shivraj Kumar");
		return extent;

	}

}
