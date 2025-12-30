import java.io.Serializable;

class User implements Serializable {

    // Recommended for version control
    private static final long serialVersionUID = 1L;

    int id;
    String name;

    // This field will NOT be serialized
    transient String password;

    public User(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }
}
