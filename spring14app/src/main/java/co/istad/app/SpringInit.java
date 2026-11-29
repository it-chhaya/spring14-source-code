package co.istad.app;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SpringInit {

    private final MyData myData;
    private final MyData myData2;

    @PostConstruct
    public void init() {
        IO.println(myData);
        IO.println(myData2);
    }

}
