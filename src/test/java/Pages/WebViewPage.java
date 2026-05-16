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

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Web page representation.
 */
public class WebViewPage extends BasePage {
    private static final String TEXT_FIELD_CLASS = "android.widget.EditText";
    private static final int MAX_WEBSITE_LOAD_TIME = 20;

    public WebViewPage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Navigates to URL.
     *
     * @param url String must be in format "http://____"
     */
    public boolean goToUrl(String url) throws InterruptedException {
        WebElement navBar = driver.findElementByClassName(TEXT_FIELD_CLASS);
        return sendKeysToElement(url, navBar, true);
    }

    /**
     * Checks if web content is loaded by switching to WebView context
     * and verifying the page has a title.
     *
     * @return true if content loaded, else false.
     */
    public boolean webDescriptionIsLoaded() throws InterruptedException {
        Thread.sleep(5000);

        Object[] contextHandles = driver.getContextHandles().toArray();

        if (contextHandles.length < 2) {
            Thread.sleep(5000);
            contextHandles = driver.getContextHandles().toArray();
            if (contextHandles.length < 2) {
                return false;
            }
        }

        String webViewContext = (String) contextHandles[contextHandles.length - 1];
        WebDriver webDriver = driver.context(webViewContext);

        try {
            WebDriverWait wait = new WebDriverWait(webDriver, MAX_WEBSITE_LOAD_TIME);
            wait.until(ExpectedConditions.not(ExpectedConditions.titleIs("")));
            String title = webDriver.getTitle();
            return title != null && !title.isEmpty();
        } catch (TimeoutException e) {
            return false;
        } finally {
            driver.context("NATIVE_APP");
        }
    }
}
