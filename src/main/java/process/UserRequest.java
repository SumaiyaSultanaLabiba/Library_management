package process;

public class UserRequest {
    private String name, password;

    public UserRequest(String name, String password)
    { this.name = name; this.password = password; };

    public String getName() { return this.name; }
    public String getPassword() { return this.password; }
    public String toFileString() {return this.name+","+this.password;}
}
