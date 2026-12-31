package be.icc.bxl.reservations.model;

public enum UserRole {

    ADMIN("Administrateur"),
    MEMBER("Membre"),
    AFFILIATE("Affilié"),
    PRESS("Critique de presse"),
    PRODUCER("Producteur");

    private final String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getValue() {
        return role;
    }
}