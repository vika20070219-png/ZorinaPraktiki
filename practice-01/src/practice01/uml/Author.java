package practice01.uml;

public class Author {
    private final String name;
    private String email;
    private final char gender;

    public Author(String name, String email, char gender) {
        char normalizedGender = Character.toLowerCase(gender);
        if (normalizedGender != 'm' && normalizedGender != 'f' && normalizedGender != 'u') {
            throw new IllegalArgumentException("Допустимые значения пола: M, F, U.");
        }
        this.name = name;
        this.email = email;
        this.gender = normalizedGender;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public char getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return "%s (%c) at %s".formatted(name, gender, email);
    }
}
