package profile;

public enum UserProfile {
    FREE("Gratuito", "Single usuário / Transações únicas"),
    BASIC("Básico", "Multi usuário / Transações únicas"),
    ULTIMATE("Ultimate", "Multi usuário / Múltiplas transações");

    private final String label;
    private final String description;

    UserProfile(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public String getLabel() { return label; }
    public String getDescription() { return description; }
}
