
package com.example.dsg.service.security;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.util.StringUtils;
import java.io.IOException;

public class ApiKeyFilter implements Filter {
  private static final String HEADER = "X-API-KEY";
  private static final String DEMO_KEY = "dev-key"; // replace in prod

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest req = (HttpServletRequest) request;

    String path = req.getRequestURI();
    if (path.startsWith("/actuator/health") ||
        path.startsWith("/v3/api-docs") ||
        path.startsWith("/swagger-ui")) {
      chain.doFilter(request, response);
      return;
    }

    String key = req.getHeader(HEADER);
    if (!StringUtils.hasText(key) || !DEMO_KEY.equals(key)) {
      ((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid API key");
      return;
    }
    chain.doFilter(request, response);
  }
}
