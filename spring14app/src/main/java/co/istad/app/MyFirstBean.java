package co.istad.app;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

// OPP (class, object, encapsulation, inheritance, polymorphism)
// Collection (ArrayList, List, Map, Hashmap)
// Stream API (lamda expression, method reference)

@Component
//@Scope("prototype")
public class MyFirstBean {
    public void sayHello() {
        IO.print("Hello Spring IoC Container");
    }
}