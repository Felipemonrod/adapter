import adapter.DatabaseAdapter;
import factory.DatabaseAdapterFactory;
import profile.UserProfile;

public class App {

    public static void main(String[] args) {
        for (UserProfile profile : UserProfile.values()) {
            System.out.println("=".repeat(55));
            System.out.println("Perfil : " + profile.getLabel());
            System.out.println("Regime : " + profile.getDescription());

            DatabaseAdapter db = DatabaseAdapterFactory.create(profile);
            System.out.println("SGBD   : " + db.getDatabaseInfo());
            System.out.println("-".repeat(55));

            db.connect();
            db.executeTransaction("INSERT INTO pedidos VALUES (1, 'Produto A', 99.90)");
            db.disconnect();

            System.out.println();
        }
    }
}
