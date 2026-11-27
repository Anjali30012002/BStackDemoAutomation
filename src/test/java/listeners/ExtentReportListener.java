
package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        String reportPath = System.getProperty("user.dir")
                + "/reports/ExtentReport.html";

        new File(System.getProperty("user.dir") + "/reports")
                .mkdirs();

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter(reportPath);

        sparkReporter.config().setDocumentTitle(
                "BStackDemo Automation Report");

        sparkReporter.config().setReportName(
                "BStackDemo Functional Test Execution");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Project", "BStackDemo Automation");
        extent.setSystemInfo("Automation Tool", "Selenium WebDriver");
        extent.setSystemInfo("Language", "Java");
        extent.setSystemInfo("Test Framework", "TestNG");
        extent.setSystemInfo("Browser", "Chrome");

        System.out.println("Extent Report Initialized!");
    }

    // Convert existing method names into assignment test case names
    private String getDisplayName(String methodName) {

        String name = methodName.toLowerCase();

        if (name.contains("valid") && name.contains("login")) {
            return "TC_001 - Login with Valid Credentials";
        }
        if (name.contains("highesttolowestpricesorting")) {
            return "Supplementary Test - Product Sorting High to Low";
        }

        if (name.contains("lowesttohighestpricesorting")) {
            return "Supplementary Test - Product Sorting Low to High";
        }

        if (name.contains("invalid") && name.contains("credentials")) {
            return "TC_002 - Login with Invalid Credentials";
        }

        if (name.contains("empty")) {
            return "TC_003 - Login with Empty Username/Password";
        }

        if (name.contains("single")) {
            return "TC_004 - Add Single Item to Cart";
        }

        if (name.contains("multiple")) {
            return "TC_005 - Add Multiple Items to Cart and Verify Cart Count";
        }

        if (name.contains("remove")) {
            return "TC_006 - Remove Item from Cart";
        }

        if (name.contains("checkout") &&
                (name.contains("without") || name.contains("empty"))) {
            return "TC_008 - Checkout Flow Without Adding Items (Negative Test)";
        }

        if (name.contains("order") || name.contains("place")) {
            return "TC_007 - Place Order with Valid Details";
        }

        // Keep locked-user testing separate from invalid credentials
        if (name.contains("locked")) {
            return "Supplementary Test - Locked User Login";
        }

        return methodName;
    }

    @Override
    public void onTestStart(ITestResult result) {

        String methodName = result.getMethod().getMethodName();
        String displayName = getDisplayName(methodName);

        ExtentTest extentTest = extent.createTest(displayName);

        test.set(extentTest);

        extentTest.info("Test execution started.");

        System.out.println("[REPORT] Started: " + displayName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String displayName =
                getDisplayName(result.getMethod().getMethodName());

        test.get().pass("Test case PASSED successfully.");

        System.out.println("[REPORT] PASSED: " + displayName);
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String displayName =
                getDisplayName(result.getMethod().getMethodName());

        test.get().fail("Test case FAILED.");

        if (result.getThrowable() != null) {
            test.get().fail(result.getThrowable());
        }

        System.out.println("[REPORT] FAILED: " + displayName);
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        String displayName =
                getDisplayName(result.getMethod().getMethodName());

        test.get().skip("Test case SKIPPED.");

        if (result.getThrowable() != null) {
            test.get().skip(result.getThrowable());
        }

        System.out.println("[REPORT] SKIPPED: " + displayName);
    }

    @Override
    public void onFinish(ITestContext context) {

        if (extent != null) {
            extent.flush();
        }

        System.out.println("----------------------------------");
        System.out.println("EXTENT REPORT GENERATED");
        System.out.println("Location: reports/ExtentReport.html");
        System.out.println("----------------------------------");
    }
}
