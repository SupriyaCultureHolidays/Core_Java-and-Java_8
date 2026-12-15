package in.check.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

// TODO ১: "/hello" URL-এর request এই ক্লাসে আসুক — আর ক্লাসটাকে HTTP Servlet বানাও (class লাইনেই)
public class HelloServlet {

    private int requestCount = 0;   // instance field — দেখো কতগুলো request একই object-এ আসে

    public HelloServlet() {
        System.out.println("[Hello] constructor");
    }

    // TODO ২: container যে একবারের setup method ডাকে — সেটা override করো, ভেতরে:
    //         System.out.println("[Hello] init()");

    // TODO ৩: GET request-এর handler override করো —
    //         প্রথম লাইনে  countRequest();
    //         query থেকে "name" পড়ো, না থাকলে "Guest"
    //         status 200, content type "text/plain", body "Hello " + name

    // TODO ৪: server বন্ধের সময় container যে cleanup method ডাকে — override করো, ভেতরে:
    //         System.out.println("[Hello] destroy()");

    // ── helper (রেডি) ──
    private void countRequest() {
        requestCount++;
        System.out.println("[Hello] doGet() #" + requestCount);
    }
}
