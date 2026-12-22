// BEFORE: one method does routing, login checks, validation and business logic.
public class BloatedRouter {
    public static String handle(String method, String path, String role, String body) {
        if (path.equals("/users")) {
            if (method.equals("GET")) {
                if (role != null) {
                    return "200 User list";
                } else {
                    return "401 Login required";
                }
            } else if (method.equals("POST")) {
                if (role != null) {
                    if (role.equals("admin")) {
                        if (body != null && !body.isBlank()) {
                            return "201 User created: " + body;
                        } else {
                            return "400 Body required";
                        }
                    } else {
                        return "403 Admin only";
                    }
                } else {
                    return "401 Login required";
                }
            } else {
                return "404 Not found";
            }
        } else if (path.equals("/orders")) {
            if (method.equals("GET")) {
                if (role != null) {
                    return "200 Order list";
                } else {
                    return "401 Login required";
                }
            } else if (method.equals("POST")) {
                if (role != null) {
                    if (body != null && !body.isBlank()) {
                        return "201 Order placed: " + body;
                    } else {
                        return "400 Body required";
                    }
                } else {
                    return "401 Login required";
                }
            } else {
                return "404 Not found";
            }
        }
        return "404 Not found";
    }
}
