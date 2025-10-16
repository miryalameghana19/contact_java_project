package pages;

import io.appium.java_client.MobileBy;
import org.openqa.selenium.WebElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class dialPad {
    private AndroidDriver driver;
    public dialPad(AndroidDriver driver){this.driver=driver; }

//    private WebElement keypadButton() {
//        WebDriverWait wait = new WebDriverWait(driver, 20);
//        return driver.findElement(MobileBy.id("com.google.android.dialer:id/dialpad_fab"));
//    }


    private WebElement keypadButton() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        WebElement dialButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        MobileBy.xpath("//com.google.android.material.floatingactionbutton.FloatingActionButton[@content-desc=\"key pad\"]\n")
                )
        );

        return dialButton;
    }

    private WebElement digitOne() {
        WebDriverWait wait =new WebDriverWait(driver,20);
        WebElement firstDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/one")
                )
        );
        return firstDigit;
    }
    private WebElement digitTwo() {
        WebDriverWait wait = new WebDriverWait(driver,20);
        WebElement secondElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/two")
                )
        );
        return secondElement;
    }
    private WebElement digitThree() {
        WebDriverWait wait = new WebDriverWait(driver,20);
        WebElement thirdDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/three")
                )
        );
        return thirdDigit;
    }
    private WebElement digitFour() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement fourthDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/four")
                )
        );
        return fourthDigit;
    }

    private WebElement digitFive() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement fifthDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/five")
                )
        );
        return fifthDigit;
    }

    private WebElement digitSix() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement sixthDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/six")
                )
        );
        return sixthDigit;
    }

    private WebElement digitSeven() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement seventhDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/seven")
                )
        );
        return seventhDigit;
    }

    private WebElement digitEight() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement eighthDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/eight")
                )
        );
        return eighthDigit;
    }

    private WebElement digitNine() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement ninthDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/nine")
                )
        );
        return ninthDigit;
    }

    private WebElement digitZero() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement zeroDigit = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/zero")
                )
        );
        return zeroDigit;
    }


    private WebElement dialButton() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement dial = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.id("com.google.android.dialer:id/dialpad_voice_call_button")
                )
        );
        return dial;
    }

    private WebElement endButton() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement end = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.AccessibilityId("End call")
                )
        );
        return end;
    }

    private WebElement add() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement addContact = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.AndroidUIAutomator("new UiSelector().text(\"Create new contact\")")
                )
        );
        return addContact;
    }

    private WebElement first() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.AndroidUIAutomator("new UiSelector().text(\"First name\")")
                )
        );
        return firstName;
    }

    private WebElement last() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement lastName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.AndroidUIAutomator("new UiSelector().text(\"Last name\")")
                )
        );
        return lastName;
    }

    private WebElement savebtn() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement save = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MobileBy.AndroidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)")
                )
        );
        return save;
    }


    public void openKeypad() {
        keypadButton().click();
    }

    public void dialNumber() {
        digitOne().click();
        digitTwo().click();
        digitThree().click();
        digitFour().click();
        digitFive().click();
        digitSix().click();
        digitSeven().click();
        digitEight().click();
        digitNine().click();
        digitZero().click();
    }

    public void newContact(){
        add().click();
    }
    public void firstName(){
        first().click();
        first().sendKeys("abc");
    }
    public void lastName(){
        last().click();
        last().sendKeys("xyz");
    }
    public void saveContact(){
        savebtn().click();
    }
    public void startCall() {
        dialButton().click();
    }
    public void endCall(){endButton().click();}

}






//package pages;
//
//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//
//public class dialPad {
//
//    AndroidDriver driver;
//
//    public dialPad(AndroidDriver driver) {
//        this.driver = driver;
//    }
//
//    /**
//     * Opens the dial pad by waiting for the dialpad FAB and clicking it.
//     */
//    public void openKeypad() {
//        try {
//            System.out.println("⏳ Waiting for dial pad button...");
//            WebDriverWait wait = new WebDriverWait(driver, 20);
//            WebElement dialButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                    By.id("com.google.android.dialer:id/dialpad_fab")
//            ));
//            dialButton.click();
//            System.out.println("📞 Dial pad opened successfully!");
//        } catch (Exception e) {
//            System.out.println("❌ Error in openKeypad(): " + e.getMessage());
//        }
//    }
//
//    /**
//     * Types a 10-digit number on the dialer by clicking each digit element.
//     * Change the digits here to type any number.
//     */
//    public void dialNumber() {
//        try {
//            System.out.println("⏳ Dialing number...");
//            WebDriverWait wait = new WebDriverWait(driver, 10);
//
//            // Example number: 1234567890 — replace as needed
//            String number = "1234567890";
//
//            for (char ch : number.toCharArray()) {
//                String digitId = digitIdForChar(ch);
//                WebElement digit = wait.until(ExpectedConditions.elementToBeClickable(By.id(digitId)));
//                digit.click();
//                // small pause can be helpful on slower emulators (optional)
//                Thread.sleep(200);
//            }
//            System.out.println("📲 Number entered: " + number);
//        } catch (InterruptedException ie) {
//            Thread.currentThread().interrupt();
//            System.out.println("❌ Interrupted while dialing: " + ie.getMessage());
//        } catch (Exception e) {
//            System.out.println("❌ Error in dialNumber(): " + e.getMessage());
//        }
//    }
//
//    /**
//     * Clicks the dial/call button to start the call.
//     */
//    public void startCall() {
//        try {
//            System.out.println("⏳ Waiting for start call button...");
//            WebDriverWait wait = new WebDriverWait(driver, 10);
//            WebElement callBtn = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.id("com.google.android.dialer:id/dialpad_voice_call_button")
//            ));
//            callBtn.click();
//            System.out.println("📞 Call started (startCall clicked)!");
//        } catch (Exception e) {
//            System.out.println("❌ Error in startCall(): " + e.getMessage());
//        }
//    }
//
//    /**
//     * Ends the call by finding the "End call" accessibility id.
//     */
//    public void endCall() {
//        try {
//            System.out.println("⏳ Waiting for End call button...");
//            WebDriverWait wait = new WebDriverWait(driver, 10);
//
//            // ExpectedConditions doesn't have a direct accessibilityId helper, so use a lambda:
//            WebElement endBtn = wait.until(d -> ((AndroidDriver) d).findElementByAccessibilityId("End call"));
//            endBtn.click();
//            System.out.println("⏹️ Call ended (endCall clicked)!");
//        } catch (Exception e) {
//            System.out.println("❌ Error in endCall(): " + e.getMessage());
//        }
//    }
//
//    /* ----------------- Helper ----------------- */
//
//    // Map digit char to resource-id used in the dialer app
//    private String digitIdForChar(char ch) {
//        switch (ch) {
//            case '0': return "com.google.android.dialer:id/zero";
//            case '1': return "com.google.android.dialer:id/one";
//            case '2': return "com.google.android.dialer:id/two";
//            case '3': return "com.google.android.dialer:id/three";
//            case '4': return "com.google.android.dialer:id/four";
//            case '5': return "com.google.android.dialer:id/five";
//            case '6': return "com.google.android.dialer:id/six";
//            case '7': return "com.google.android.dialer:id/seven";
//            case '8': return "com.google.android.dialer:id/eight";
//            case '9': return "com.google.android.dialer:id/nine";
//            default: throw new IllegalArgumentException("Unsupported digit: " + ch);
//        }
//    }
//}
