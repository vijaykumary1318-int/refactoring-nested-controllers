public class Main {
    public static void main(String[] args) {
        Router router = new Router(new UserController(), new OrderController());
        int passed = 0, total = 0;

        // Send every combination to both versions and compare the responses.
        for (String method : new String[]{"GET", "POST", "DELETE"})
            for (String path : new String[]{"/users", "/orders", "/unknown"})
                for (String role : new String[]{null, "user", "admin"})
                    for (String body : new String[]{null, " ", "Ravi"}) {
                        String before = BloatedRouter.handle(method, path, role, body);
                        String after = router.handle(new Request(method, path, role, body));
                        total++;
                        if (before.equals(after)) passed++;
                    }

        System.out.println(router.handle(new Request("GET", "/users", "user", null)));
        System.out.println(router.handle(new Request("POST", "/users", "user", "Ravi")));
        System.out.println(router.handle(new Request("POST", "/users", "admin", "Ravi")));
        System.out.println(router.handle(new Request("POST", "/orders", "user", " ")));
        System.out.println("Tests passed: " + passed + "/" + total);
    }
}
