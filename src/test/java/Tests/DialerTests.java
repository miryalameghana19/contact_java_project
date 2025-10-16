package Tests;

import base.BaseClass;
import org.testng.annotations.Test;
import pages.Message;
import pages.openApp;
import pages.dialPad;


import java.util.concurrent.TimeUnit;

public class DialerTests extends BaseClass {

    @Test
    public void testOpenPhoneApp() {
        openApp dialer = new openApp(driver);
        dialer.openPhone();

    }
    @Test
    public void testMakeCall(){
        dialPad call = new dialPad(driver);
        call.openKeypad();
        call.dialNumber();
//        call.newContact();
//        call.firstName();
//        call.lastName();
//        call.saveContact();
        call.startCall();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        call.endCall();
    }
    @Test
    public void testMessage(){
        Message Msg= new Message(driver);
        Msg.openMessage();
    }
}




