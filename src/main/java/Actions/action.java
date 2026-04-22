package Actions;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class action {

    public static void click(WebDriver driver, ExtentTest test, WebElement element) {
        try {
            if (!element.isDisplayed()) {
                System.out.println("Element not visible to click");
                if (test != null) test.log(Status.FAIL, "Element not visible to click");
                return;
            }
            String tag = element.getTagName();
            String type = element.getAttribute("type");
            String id = element.getAttribute("id");
            String text = element.getText().trim();
            String labelText = null;
            if (id != null && !id.isEmpty()) {
                try {
                    WebElement label = driver.findElement(By.cssSelector("[for='" + id + "']"));
                    labelText = label.getText().trim();
                } catch (NoSuchElementException ignored) {
                }
            }
            element.click();
            String targetName = (labelText != null && !labelText.isEmpty()) ? labelText : (!text.isEmpty() ? text : "element");
            String msg = getClickMessage(type, tag, targetName);
            System.out.println(msg);
            if (test != null) test.log(Status.PASS, msg);
        } catch (Exception e) {
            String msg = "Failed to perform click: " + e.getMessage();
            System.out.println(msg);
            String screenshotPath = Screenshot.capture(driver, "click_error");
            if (test != null) test.fail(msg, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        }
    }

    private static String getClickMessage(String type, String tag, String targetName) {
        if ("checkbox".equalsIgnoreCase(type)) {
            return "Checked checkbox: " + targetName;
        } else if ("submit".equalsIgnoreCase(type)) {
            return "Clicked button: " + targetName;
        } else if ("text".equalsIgnoreCase(type) || "number".equalsIgnoreCase(type)) {
            return "Clicked textbox: " + targetName;
        } else if ("textarea".equalsIgnoreCase(tag)) {
            return "Clicked textarea: " + targetName;
        } else if ("select".equalsIgnoreCase(tag)) {
            return "Clicked dropdown: " + targetName;
        } else if ("option".equalsIgnoreCase(tag)) {
            return "Selected option: " + targetName;
        } else {
            return "Clicked on: " + targetName;
        }
    }

    public static void type(WebDriver driver, ExtentTest test, WebElement element, String value) {
        try {
            if (!element.isDisplayed()) {
                System.out.println("Textbox not visible to enter value");
                if (test != null) test.log(Status.FAIL, "Textbox not visible to enter value");
                return;
            }
            element.clear();
            element.sendKeys(value);
            String id = element.getAttribute("id");
            String labelText = "Textbox";
            if (id != null && !id.isEmpty()) {
                try {
                    WebElement label = driver.findElement(By.cssSelector("[for='" + id + "']"));
                    if (label.getText() != null && !label.getText().trim().isEmpty()) {
                        labelText = label.getText().trim() + " textbox";
                    }
                } catch (NoSuchElementException ignored) {
                }
            }
            String msg = "Entered '" + value + "' in " + labelText;
            System.out.println(msg);
            if (test != null) test.log(Status.PASS, msg);
        } catch (Exception e) {
            String msg = "Failed to enter value in textbox - " + e.getMessage();
            System.out.println(msg);
            String screenshotPath = Screenshot.capture(driver, "type_error");
            if (test != null) test.fail(msg, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        }
    }
}