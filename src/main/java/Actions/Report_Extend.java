package Actions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Report_Extend {
    public static ExtentReports extent;
    public static ExtentTest test;
    public static String reportPath;

    @BeforeSuite(alwaysRun = true)
    public void startReport() {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
        String folder = System.getProperty("user.dir") + "/Extent-Reports";
        new File(folder).mkdirs();
        
        reportPath = folder + "/AutomationReport_" + time + ".html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Project", "Extent Report Implementation");
        extent.setSystemInfo("Module", "Automation");
        extent.setSystemInfo("User", "Akash");

        System.out.println("Extent report created at: " + reportPath);
    }

    @AfterSuite(alwaysRun = true)
    public void endReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Extent report flushed successfully.");
        }
    }
}