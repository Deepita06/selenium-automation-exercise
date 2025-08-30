package automationExercise.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import automationExercise.base.DriverFactory;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener, ISuiteListener {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static String reportDir;

	@Override
	public void onStart(ISuite suite) {
		// For Timestamp report directory format
		reportDir = "reports" + File.separator + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		new File(reportDir).mkdirs();

		// Setup ExtentSparkReporter
		String reportPath = reportDir + File.separator + "index.html";
		ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
		spark.config().setTheme(Theme.STANDARD);
		spark.config().setDocumentTitle("Automation Exercise Test Report");
		spark.config().setReportName("UI Automation Suite");

		extent = new ExtentReports();
		extent.attachReporter(spark);
	}

	@Override
	public void onFinish(ISuite suite) {
		if (extent != null) {
			extent.flush();
		}
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest testname = extent.createTest(result.getMethod().getMethodName());
		test.set(testname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		RetryAnalyzer retryAnalyzer = null;
		if (result.getMethod().getRetryAnalyzer(result) != null) {
			retryAnalyzer = (RetryAnalyzer) result.getMethod().getRetryAnalyzer(result);
		}
		int retryCount = (retryAnalyzer != null) ? retryAnalyzer.getRetryCount() : 0;

		String retryMsg = retryCount > 0 ? " (Retry #" + retryCount + ")" : "";
		test.get().log(Status.FAIL, "Test Failed" + retryMsg);
		test.get().fail(result.getThrowable());

		WebDriver driver = DriverFactory.getDriver();
		if (driver != null) {
			try {
				File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				String screenshotDir = reportDir + File.separator + "screenshots";
				new File(screenshotDir).mkdirs();
				String destPath = screenshotDir + File.separator + result.getMethod().getMethodName()
						+ retryMsg.replace(" ", "_") + ".png";

				FileUtils.copyFile(src, new File(destPath));
				test.get().addScreenCaptureFromPath(destPath);
			} catch (IOException e) {
				test.get().warning("Could not attach screenshot: " + e.getMessage());
			}
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().log(Status.SKIP, "Test Skipped");
	}

	// Unused methods left empty
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {
	}

	@Override
	public void onFinish(ITestContext context) {
	}
}
