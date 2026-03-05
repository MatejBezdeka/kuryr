package CV1;

public class Main {
    public static void main(String[] args) {
        User u1;
        User u2;
        try {
            u1 = new User("admin", "AdminAdmin");
        }catch (Exception e) {
            u1 = null;
        }
    }
}
