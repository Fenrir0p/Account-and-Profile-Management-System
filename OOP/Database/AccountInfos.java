package Database;

import PersonalDatas.PersonalInfo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Properties;

public class AccountInfos {

    private static final String FILE = "personal-info.txt";

    public static void saveUserInfos(PersonalInfo user) {
        Properties info = loadProperties();
        String prefix = makePrefix(user.getGmail());

        info.setProperty(prefix + "username", value(user.getUsername()));
        info.setProperty(prefix + "firstName", value(user.getFirstName()));
        info.setProperty(prefix + "lastName", value(user.getLastName()));
        info.setProperty(prefix + "phoneNumber", value(user.getPhoneNumber()));
        info.setProperty(prefix + "securityQuestion",
                value(user.getSecurityQuestion()));
        info.setProperty(prefix + "securityAnswer",
                value(user.getSecurityAnswer()));
        info.setProperty(prefix + "setupComplete",
                Boolean.toString(user.isSetUpComplete()));

        try (FileOutputStream out = new FileOutputStream(FILE)) {
            info.store(out, "Saved user profile information");
        } catch (IOException e) {
            System.out.println(
                    "Error saving personal information: " + e.getMessage()
            );
        }
    }

    public static void loadUserInfos(PersonalInfo user) {
        Properties info = loadProperties();
        String prefix = makePrefix(user.getGmail());

        user.setUsername(info.getProperty(prefix + "username", ""));
        user.setFirstName(info.getProperty(prefix + "firstName", ""));
        user.setLastName(info.getProperty(prefix + "lastName", ""));
        user.setPhoneNumber(info.getProperty(prefix + "phoneNumber", ""));
        user.setSecurityQuestion(
                info.getProperty(prefix + "securityQuestion", "")
        );
        user.setSecurityAnswer(
                info.getProperty(prefix + "securityAnswer", "")
        );
        user.setSetUpComplete(Boolean.parseBoolean(
                info.getProperty(prefix + "setupComplete", "false")
        ));
    }

    private static Properties loadProperties() {
        Properties info = new Properties();

        try (FileInputStream in = new FileInputStream(FILE)) {
            info.load(in);
        } catch (FileNotFoundException e) {
            // The profile file is created when the first profile is saved.
        } catch (IOException e) {
            System.out.println(
                    "Error loading personal information: " + e.getMessage()
            );
        }

        return info;
    }

    private static String makePrefix(String gmail) {
        String encodedGmail = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(
                        gmail.toLowerCase().getBytes(StandardCharsets.UTF_8)
                );

        return "user." + encodedGmail + ".";
    }

    private static String value(String text) {
        return text == null ? "" : text;
    }
}