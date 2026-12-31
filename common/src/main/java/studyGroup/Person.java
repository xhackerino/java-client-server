package studyGroup;

import java.io.Serializable;

/**
 * The admin of a study group.
 */
public class Person implements Serializable {

    private static final long serialVersionUID = 7895807501343981770L;

    private final String name; //Not null, not empty
    private final String passportID; //Not null
    private final Color eyeColor; //Not null
    private final Country nationality; //May be null

    /**
     * Person constructor.
     *
     * @param name        Name. Not null, not empty
     * @param passportID  Passport number. Not null
     * @param eyeColor    Eye color. Not null
     * @param nationality Nationality. Not null
     */
    public Person(String name, String passportID, Color eyeColor, Country nationality) {
        this.name = name;
        this.passportID = passportID;
        this.eyeColor = eyeColor;
        this.nationality = nationality;
    }
    public String getName() {
        return name;
    }


    public String getPassportID() {
        return passportID;
    }

    public Color getEyeColor() {
        return eyeColor;
    }


    public Country getNationality() {
        return nationality;
    }

    @Override
    public String toString() {
        return "Person {" +
                "name ='" + name + '\'' +
                ", passport ID ='" + passportID + '\'' +
                ", eye color = " + eyeColor +
                ", nationality = " + nationality +
                '}';
    }
}
