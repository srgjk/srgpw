package pwsessons;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Playwright;

public class API {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		APIRequestContext request = playwright.request().newContext();
		APIResponse response = request.get("https://restful-booker.herokuapp.com/booking");
		
		
		System.out.println("Status code : "+response.status());
		String responseBody = response.text();
		System.out.println("Response Body : "+responseBody);
		
		
		JsonObject jsonResposne = JsonParser.parseString(responseBody).getAsJsonObject();
		String firstName = jsonResposne.get("firstName").getAsString();
		System.out.println(firstName);
		request.dispose();
		playwright.close();
	}
}