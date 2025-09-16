package Utils;

import io.github.cdimascio.dotenv.Dotenv;

public class Config {
    private static final Dotenv dotenv = Dotenv.load();

    public static String getPassword() {
        return dotenv.get("PASSWORD");
    }

    public static String getPasskey(){
        return dotenv.get("PASSKEY");
    }
}
