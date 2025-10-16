    package pages;

    import io.appium.java_client.MobileBy;
    import io.appium.java_client.android.AndroidDriver;
    import org.openqa.selenium.WebElement;

    public class openApp {
        private AndroidDriver driver;

        public openApp(AndroidDriver driver) {
            this.driver = driver;
        }

        private WebElement phoneIcon() {
            return driver.findElement(MobileBy.AccessibilityId("Phone"));
        }

        public void openPhone() {
            phoneIcon().click();
        }
    }




