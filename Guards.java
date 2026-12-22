import java.util.function.Function;

// Reusable checks that wrap a handler and return early on failure.
public final class Guards {
    private Guards() {}

    public static Function<Request, String> loggedIn(Function<Request, String> next) {
        return req -> req.role() == null ? "401 Login required" : next.apply(req);
    }

    public static Function<Request, String> adminOnly(Function<Request, String> next) {
        return loggedIn(req -> "admin".equals(req.role()) ? next.apply(req) : "403 Admin only");
    }

    public static Function<Request, String> hasBody(Function<Request, String> next) {
        return req -> req.body() == null || req.body().isBlank() ? "400 Body required" : next.apply(req);
    }
}
