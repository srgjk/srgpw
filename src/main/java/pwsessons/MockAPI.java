package pwsessons;
import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
public class MockAPI {
	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.route("https://fruit.ceo/api/breeds/image/random", route -> {
		    List<Dictionary<String, Object>> data = new ArrayList<>();
		    Hashtable<String, Object> dict = new Hashtable<>();
		    dict.put("name", "Strawberry");
		    dict.put("id", 21);
		    data.add(dict);

		    route.fulfill();
		});

		page.navigate("https://demo.playwright.dev/api-mocking");
		assertThat(page.getByText("Strawberry")).isVisible();
}

	private static Locator assertThat(Locator byText) {
		// TODO Auto-generated method stub
		return null;
	}
}