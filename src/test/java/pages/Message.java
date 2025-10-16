package pages;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

public class Message {
    private AndroidDriver driver;

    public Message(AndroidDriver driver) {
        this.driver = driver;
    }

    private WebElement MsgIcon() {
        return driver.findElement(MobileBy.AccessibilityId("Message"));
    }

    public void openMessage() {
        MsgIcon().click();
    }
}

