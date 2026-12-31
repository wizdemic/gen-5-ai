import java.util.*;

public enum Gender {
    MALE("Male"),
    FEMALE("Female"),
    GENDERLESS("Genderless");

    private final String genderDisplay;

    Gender(String genderDisplay) {
        this.genderDisplay = genderDisplay;
    }

    public String getGender() {
        return this.genderDisplay;
    }
}
