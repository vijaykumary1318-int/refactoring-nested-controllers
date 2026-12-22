public class OrderController implements Controller {
    @Override
    public void register(Router router) {
        router.add("GET", "/orders", Guards.loggedIn(req -> "200 Order list"));
        router.add("POST", "/orders", Guards.loggedIn(Guards.hasBody(req -> "201 Order placed: " + req.body())));
    }
}
