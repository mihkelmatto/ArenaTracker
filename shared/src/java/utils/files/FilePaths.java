package utils.files;

public enum FilePaths {
    KEY_UUID("key-uuid.json"),
    ALIAS_NAME("alias-name.json"),
    CHAMPIONS("championdata.json"),
    PROPERTIES("properties.json"),
    LOCKFILE("lockfile"),

    DIR_IMAGE("data/images"),
    
    TEST("test.json"),
    TEST2("test2.json");

    private final String value;

    FilePaths(String value){
        this.value = value;
    }

    public String value(){
        return value;
    }
}
