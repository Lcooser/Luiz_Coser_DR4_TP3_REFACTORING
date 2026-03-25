public class Client {
    private final String name;
    private final String email;

    public Client(String name, String email) {
        validateText(name, "Nome do cliente");
        validateText(email, "E-mail do cliente");
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    private void validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " deve ser informado.");
        }
    }
}
