✅ 1. Request Lifecycle

When a curl request sends a POST /users, it first reaches the DispatcherServlet, which is the front controller in Spring. The DispatcherServlet looks for the correct handler using handler mappings and forwards the request to the appropriate controller method. The Handler Adapter then invokes the createUser method in the controller. Before invoking, Spring also converts the incoming request body into a Java object if @RequestBody is used. Finally, the controller method executes and returns a response back through the same flow.

✅ 2. Serialization

When a JSON payload like {"name":"Priya","upiId":"priya@okaxis"} is sent, Spring uses Jackson (ObjectMapper) to convert it into a Java User object. This process is called deserialization and is triggered by the @RequestBody annotation. If the JSON key is upi_id instead of upiId, the mapping will fail because it does not match the Java field name. As a result, the upiId field in the object will be null unless explicitly handled using annotations like @JsonProperty. This shows the importance of consistent naming between JSON and Java fields.

✅ 3. Spring Boot Features

Spring Boot provides three main features: embedded server, auto-configuration, and production-ready defaults. In this project, the embedded server is Tomcat, which runs automatically without needing external setup. Auto-configuration is seen when Spring Boot configures the database and JPA based on the dependencies added. Production-ready defaults are visible in things like default logging, error handling, and sensible configurations that allow the app to run with minimal setup. These features reduce manual configuration and speed up development.

✅ 4. Spring vs Spring Boot

If plain Spring was used, we would have to manually configure the server, dispatcher servlet, database connections, and dependency management. We would also need to write XML or Java-based configuration for almost everything. Spring Boot simplifies this by automatically configuring components based on dependencies and providing an embedded server. It removes boilerplate setup and allows developers to focus on business logic. This is why Spring Boot is preferred for building modern applications quickly.

✅ 5. Stateless REST

Stateless means that each request is independent and the server does not store any client-specific information between requests. In the /transactions endpoint, every request contains all the required data like sender, receiver, and amount. This is important when running multiple servers behind a load balancer because any server can handle any request. There is no dependency on previous requests or server memory. This improves scalability and reliability in distributed systems.

✅ 6. Persistence

If transactions were stored in a Java List, all the data would be lost when the server restarts because it exists only in memory. By using a database like H2 or MySQL, the data is persisted and remains available even after a restart. This is critical for a payments system where transaction history must be reliable and permanent. Losing transaction data would lead to serious financial and trust issues. Therefore, persistence ensures durability and consistency of data.