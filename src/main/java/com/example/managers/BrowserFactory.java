package com.example.managers;

import com.example.constants.AppConfig;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;

import java.awt.*;
import java.nio.file.Paths;


public class BrowserFactory {
    Playwright playwright;
    Browser browser;
    BrowserContext browserContext;
    Page page;

    public void createBrowser(String browserName){
        playwright = Playwright.create();

        System.out.println("Create Chrome browser");
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));

        PageManager.setBrowser(browser);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) screenSize.getWidth();
        int height = (int) screenSize.getHeight();
        System.out.println("Screen Browser Width (default): " + width);
        System.out.println("Screen Browser Height (default): " + height);

        if(AppConfig.HEADLESS) {
            browserContext = PageManager.getBrowser().newContext(new Browser.NewContextOptions()
                            .setViewportSize(AppConfig.VIEWPORT_WIDTH, AppConfig.VIEWPORT_HEIGHT)
                            .setRecordVideoDir(Paths.get(AppConfig.VIDEO_RECORD_PATH))
                            .setRecordVideoSize(AppConfig.VIEWPORT_WIDTH, AppConfig.VIEWPORT_HEIGHT)
                    //.setDeviceScaleFactor(1)
            );
        }else {
            browserContext = PageManager.getBrowser().newContext(new Browser.NewContextOptions()
                            .setViewportSize(null)
                            .setRecordVideoDir(Paths.get(AppConfig.VIDEO_RECORD_PATH))
                            .setRecordVideoSize(width, height)
                    //.setDeviceScaleFactor(1)
            );
        }

        PageManager.setBrowserContext(browserContext);
        page = PageManager.getBrowserContext().newPage();
        page.waitForLoadState(LoadState.LOAD, new Page.WaitForLoadStateOptions().setTimeout(AppConfig.TIMEOUT_PAGE_LOAD));

        PageManager.setPage(page);
    }
}
