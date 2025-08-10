package model;

public class User {
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    private String username;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private String password;

    public String getHoVaTen() {
        return hoVaTen;
    }

    public void setHoVaTen(String hoVaTen) {
        this.hoVaTen = hoVaTen;
    }

    private String hoVaTen;

    public User(){

    }

    public User(String username, String password, String hoVaTen ){
        this.username = username;
        this.password= password;
        this.hoVaTen = hoVaTen;
    }


    @Override
    public String toString() {
        return "user{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", hoVaTen='" + hoVaTen + '\'' +
                '}';
    }
}
