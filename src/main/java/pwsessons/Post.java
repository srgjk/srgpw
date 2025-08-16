package pwsessons;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class Post {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
APIRequestContext request = playwright.request().newContext();
		
		
		//Request Payload
		
		Map<String,Object> data = new HashMap<>();
		data.put("id", "2");
		data.put("username", "Donald");
		data.put("password", "Trump");
		
		APIResponse response = request.post("https://fakerestapi.azurewebsites.net/api/v1/Users",RequestOptions.create().setData(data));
		
		System.out.println("Status code: "+response.status());
		
		
		request.dispose();
		playwright.close();
	}
}
