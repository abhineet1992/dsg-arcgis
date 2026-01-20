
package com.example.dsg.desktop.service;

import okhttp3.*;
import java.io.IOException;
import java.util.List;

public class DsgServiceClient {
  private final OkHttpClient http = new OkHttpClient();
  private final String baseUrl;
  private final String apiKey;

  public DsgServiceClient(String baseUrl, String apiKey) {
    this.baseUrl = baseUrl;
    this.apiKey = apiKey;
  }

  public List<Double> normalizeClip(List<Double> samples, double srMs, double clipStd) throws IOException {
    String json = String.format("{"samples": %s, "sampleRateMs": %s, "clipStdDevs": %s}", samples.toString(), srMs, clipStd);
    Request req = new Request.Builder()
        .url(baseUrl + "/api/geophysics/filter/normalize-clip")
        .addHeader("X-API-KEY", apiKey)
        .post(RequestBody.create(json, MediaType.parse("application/json")))
        .build();
    try (Response res = http.newCall(req).execute()) {
      if (!res.isSuccessful()) throw new IOException("Bad response " + res.code());
      String body = res.body().string();
      int start = body.indexOf("[");
      int end = body.indexOf("]");
      if (start < 0 || end < 0 || end <= start) return java.util.List.of();
      String arr = body.substring(start + 1, end).trim();
      if (arr.isEmpty()) return java.util.List.of();
      String[] parts = arr.split(",");
      return java.util.Arrays.stream(parts).map(String::trim).map(Double::parseDouble).toList();
    }
  }
}
