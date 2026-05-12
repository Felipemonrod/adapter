package factory;

import adapter.DatabaseAdapter;
import adapter.FirebirdAdapter;
import adapter.MySQLAdapter;
import adapter.ParadoxAdapter;
import profile.UserProfile;

public class DatabaseAdapterFactory {

    public static DatabaseAdapter create(UserProfile profile) {
        return switch (profile) {
            case FREE     -> new ParadoxAdapter();
            case BASIC    -> new FirebirdAdapter();
            case ULTIMATE -> new MySQLAdapter();
        };
    }
}
