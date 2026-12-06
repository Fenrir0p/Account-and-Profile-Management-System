package Authentication;

public class AdminAccount {
    private static final String GMAIL = "admin@school.com";
    private static final String PASSWORD = "ChangeThisForYourDemo";

    private AdminAccount() {

    }

    public static boolean matches(String gmail, String password) {
        return GMAIL.equalsIgnoreCase(gmail)
                && PASSWORD.equals(password);
    }
}