package in.check.filter.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// TODO ৩: (annotation দুটো) — chain-এ ১ নম্বর
public class ApiKeyFilter /* TODO ৩ */ {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // Filter পায় generic Servlet object; header/status-এর জন্য HTTP-তে cast
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        System.out.println("ApiKeyFilter  before  " + httpRequest.getRequestURI());

        // TODO ৪: header "x-api-key" না থাকলে / "secret123" না হলে -> 401 + এই JSON, তারপর থামো
        //         {"message":"Invalid or missing API key"}

        // TODO ৫

        System.out.println("ApiKeyFilter  after");
    }
}
