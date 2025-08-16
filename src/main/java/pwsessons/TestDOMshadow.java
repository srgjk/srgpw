package pwsessons;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TestDOMshadow {

	public static void main(String[] args) {
		Playwright pw = Playwright.create(); 

		Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));



		Page page = browser.newPage();

		page.navigate("https://books-pwakit.appspot.com/explore?q=");

		page.locator("#input").fill("rahulshettyacademy.com"); //shadow dom element



		page.pause();

		page.close();

		browser.close();

		pw.close();

		}

		}