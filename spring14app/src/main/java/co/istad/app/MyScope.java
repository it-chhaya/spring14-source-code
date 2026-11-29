package co.istad.app;

public enum MyScope {
    SINGLETON("singleton"),
    PROTOTYPE("prototype")
    ;

    private final String value;

    public String getValue() {
        return value;
    }

    MyScope(String prototype) {
        this.value = prototype;
    }
}
