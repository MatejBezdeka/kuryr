package CV1;

public class User {
    private String username;
    private String password;

    public User(String username, String password) throws Exception {
        //set pass
        if (!IsPasswordValid(password)) {throw new Exception("Neplatné heslo");}
        this.username = username;
        this.password = password;
    }
    public String getUsername() {return username;}
    public boolean CheckPassword(String password) {
        return this.password.equals(password);
    }
    public void SetNewPassword(String oldPassword,String newPassword) throws Exception {
        if (!oldPassword.equals(this.password)) {throw new Exception("neshodující se heslo");}
        if (!IsPasswordValid(newPassword)){throw new Exception("neplatné nové heslo");}
        this.password = newPassword;
    }

    static boolean IsPasswordValid(String password) {
        return password != null && password.length() >= 8;
    }
}
