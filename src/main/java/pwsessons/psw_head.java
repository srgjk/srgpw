package pwsessons;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class psw_head {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch();
		Page page = browser.newPage();
		page.navigate("https://www.amazon.in/");
		String title = page.title();
		System.out.println("page title is : "+title);
		
		browser.close();
		playwright.close();
		
		

	}

}
