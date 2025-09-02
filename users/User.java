package academiadev.users;

import java.util.List;

public abstract class User {
    private String name;
    public String getName() {
        return name;
    }
    private String email;
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Boolean getPrivilege() {
        return privilege;
    }
    public void setPrivilege(Boolean privilege) {
        this.privilege = privilege;
    }
    protected Boolean privilege;
    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.privilege = false;
    }
    
}
