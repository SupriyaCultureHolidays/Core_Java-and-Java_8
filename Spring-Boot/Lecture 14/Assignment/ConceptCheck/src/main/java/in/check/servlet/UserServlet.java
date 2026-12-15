package in.check.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// TODO ৫: "/users" URL-এর request এই ক্লাসে আসুক — আর ক্লাসটাকে HTTP Servlet বানাও
public class UserServlet {

    // লেকচারের UserService-এর Map-এর ছোট রূপ: id → name (memory-তে, restart হলে মুছে যায়)
    private final Map<Integer, String> users = new ConcurrentHashMap<>();

    // POST /users?id=1&name=Rahim          (TODO ৫ হলে এই method দুটোর উপরে @Override বসাতে পারো)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // TODO ৬: query থেকে id আর name পড়ো
        String idParam = null;
        String name = null;

        // TODO ৭: id বা name না থাকলে → status 400, body {"message":"id and name are required"}
        //         (নিচের writeJson দিয়ে) — তারপর method এখানেই শেষ

        int id = Integer.parseInt(idParam);
        users.put(id, name);
        writeJson(response, 201, "{\"message\":\"User added\",\"id\":" + id + "}");
    }

    // GET /users  (কতজন)   বা   GET /users?id=1  (একজন)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // TODO ৬: query থেকে id পড়ো
        String idParam = null;
        if (idParam == null) {
            writeJson(response, 200, "{\"count\":" + users.size() + "}");
            return;
        }

        int id = Integer.parseInt(idParam);
        String name = users.get(id);

        // TODO ৮: এই id-র user না থাকলে → status 404, body {"message":"User not found"}
        //         — তারপর method এখানেই শেষ

        writeJson(response, 200, "{\"id\":" + id + ",\"name\":\"" + name + "\"}");
    }

    // ── helper (রেডি): status + content type + body একসাথে ──
    private void writeJson(HttpServletResponse response, int status, String body) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.getWriter().write(body);
    }
}
