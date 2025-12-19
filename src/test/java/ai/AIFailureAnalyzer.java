package ai;
import okhttp3.*;
import java.io.IOException;

public class AIFailureAnalyzer {

private static final String API_KEY = System.getenv("OPENAI_API_KEY");

public static String analyzeFailure(String errorLog) throws IOException {

OkHttpClient client = new OkHttpClient();

String prompt = "Analyze this Selenium test failure and explain the root cause in simple words:\n" + errorLog;

String json = "{\"model\":\"gpt-4.1-mini\",\"messages\":[{\"role\":\"user\",\"content\":\"" + prompt + "\"}]}";

RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));

Request request = new Request.Builder()
.url("https://api.openai.com/v1/chat/completions")
.addHeader("Authorization", "Bearer " + API_KEY)
.post(body)
.build();

Response response = client.newCall(request).execute();
return response.body().string();
  }
}