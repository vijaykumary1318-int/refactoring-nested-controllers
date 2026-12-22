import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class Router {
    private final Map<String, Function<Request, String>> routes = new HashMap<>();

    public Router(Controller... controllers) {
        for (Controller c : controllers) c.register(this);
    }

    public void add(String method, String path, Function<Request, String> handler) {
        routes.put(method + " " + path, handler);
    }

    public String handle(Request req) {
        Function<Request, String> handler = routes.get(req.method() + " " + req.path());
        return handler == null ? "404 Not found" : handler.apply(req);
    }
}
