/*
 * Copyright 2014-2016 Amazon.com, Inc. or its affiliates. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License").
 * You may not use this file except in compliance with the License.
 * A copy of the License is located at
 *
 * http://aws.amazon.com/apache2.0
 *
 * or in the "license" file accompanying this file. This file is distributed
 * on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
 * express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */

package Pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class TabViewPage extends BasePage{
    private static final double START_OFFSET = 0.95;
    private static final double END_OFFSET = 0.05;
    private static final int SWIPE_DURATION = 1000;
    private static final int ALERT_POP_UP_DELAY = 1000;

    @AndroidFindBy(id = "container_body")
    private MobileElement tabViewContainer;

    public TabViewPage(AppiumDriver driver) {
        super(driver);
    }

    public void turnPageLeft() throws InterruptedException {
        acceptBadVideoAlert();
        Dimension size = driver.manage().window().getSize();
        int startX = (int) (size.width * START_OFFSET);
        int endX = (int) (size.width * END_OFFSET);
        int startY = size.height / 4;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new Pause(finger, Duration.ofMillis(SWIPE_DURATION)));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(SWIPE_DURATION), PointerInput.Origin.viewport(), endX, startY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));

        acceptBadVideoAlert();
    }

    private void acceptBadVideoAlert() throws InterruptedException {
        Thread.sleep(ALERT_POP_UP_DELAY);

        if (!driver.findElementsById("android:id/message").isEmpty()) {
            WebElement okButton = driver.findElementById("android:id/button1");
            okButton.click();
        }
    }
}
