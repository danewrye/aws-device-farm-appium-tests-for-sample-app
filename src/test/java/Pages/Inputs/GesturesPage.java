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

package Pages.Inputs;

import Pages.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class GesturesPage extends BasePage {
    @AndroidFindBy(id = "com.amazonaws.devicefarm.android.referenceapp:id/input_gesture_action_pad")
    private MobileElement gestureBox;

    @AndroidFindBy(id = "com.amazonaws.devicefarm.android.referenceapp:id/input_gesture_content")
    private MobileElement display;

    public GesturesPage(AppiumDriver driver) {
        super(driver);
    }

    public void singlePress() {
        gestureBox.click();
    }

    public void longPress() {
        Point center = gestureBox.getCenter();
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);
        longPress.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), center.x, center.y));
        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(new Pause(finger, Duration.ofSeconds(2)));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(longPress));
    }

    public void flingGesture() {
        try {
            Point center = gestureBox.getCenter();
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence fling = new Sequence(finger, 1);
            fling.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), center.x, center.y));
            fling.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            fling.addAction(finger.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(), center.x, center.y - 200));
            fling.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(fling));
        } catch (Exception e) {}
    }

    public String getLastAction(){
        String[] entries = display.getText().split("\n");
        return entries[entries.length - 1];
    }
}
