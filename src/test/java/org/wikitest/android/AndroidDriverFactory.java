package org.wikitest.android;

import com.android.ddmlib.AndroidDebugBridge;
import com.android.ddmlib.IDevice;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class AndroidDriverFactory {
    public static AndroidDriver createAndroidDriver() throws Exception {
        Path apk = Paths.get("build", "apk", "wikipedia-fdroid.apk").toAbsolutePath();
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setDeviceName("Android")
                .setAutomationName("UiAutomator2")
                .setApp(apk.toString())
                .setUdid(getDevice())
                .setFullReset(true)
                .setNoReset(false)
                .setAutoGrantPermissions(true)
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity");

        AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        return driver;
    }

    private static String getDevice() {
        AndroidDebugBridge.init(false);
        AndroidDebugBridge bridge = AndroidDebugBridge.createBridge(2, TimeUnit.SECONDS);
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < 2000) {
            IDevice[] devices = bridge.getDevices();
            if (devices.length > 0) {
                return devices[0].getSerialNumber();
            }
        }
        throw new RuntimeException("No devices connected!");
    }
}
