package in.check.filter.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// TODO ৬: (annotation দুটো) — chain-এ ২ নম্বর
public class TimingFilter /* TODO ৬ */ {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        long start = System.currentTimeMillis();

        System.out.println("  TimingFilter  before  " + httpRequest.getMethod() + " " + httpRequest.getRequestURI());

        // TODO ৭: response-এ "X-Request-ID" header — মান random UUID

        // TODO ৮: request সামনে পাঠাও; নিচের দুই লাইন যেন সবসময় চলে (ভেতরে exception হলেও)
        long ms = System.currentTimeMillis() - start;
        System.out.println("  TimingFilter  after   status=" + httpResponse.getStatus() + " (" + ms + " ms)");
    }
}
