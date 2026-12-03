package es.etg.jackson.model;

public class User {
    private int id;
    private int name;
    private String username;
    private String email;

    public User() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getName() { return name; }
    public void setName(int name) { this.name = name; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', username='" + username + "', email='" + email + "'}";
    }
}
