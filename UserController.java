public class UserController implements Controller {
    @Override
    public void register(Router router) {
        router.add("GET", "/users", Guards.loggedIn(req -> "200 User list"));
        router.add("POST", "/users", Guards.adminOnly(Guards.hasBody(req -> "201 User created: " + req.body())));
    }
}
