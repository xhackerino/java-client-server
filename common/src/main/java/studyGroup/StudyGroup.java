package studyGroup;

import commands.base.User;

import java.io.Serializable;
import java.time.ZonedDateTime;

/**
 * The main element of the collection: one study group.
 */
public class StudyGroup implements Comparable<StudyGroup>, Serializable {

    private static final long serialVersionUID = -4885580750134398770L;

    private Long id; //Not null, greater than 0, unique, generated automatically
    private String owner;
    private String name; //Not null, not empty
    private Coordinates coordinates; //Not null
    private java.time.ZonedDateTime creationDate; //Not null, generated automatically
    private long studentsCount; //Greater than 0
    private Long expelledStudents; //Greater than 0, may be null
    private FormOfEducation formOfEducation; //May be null
    private Semester semesterEnum; //Not null
    private Person groupAdmin; //Not null

    /**
     * @param id               ID. Not null, greater than 0, unique, generated automatically
     * @param owner            Owner of the element
     * @param name             Name. Not null, not empty
     * @param coordinates      Coordinates. Not null
     * @param creationDate     Creation Date. Not null, generated automatically
     * @param studentsCount    Students Count. Greater than 0
     * @param expelledStudents Expelled Students. Greater than 0, may be null
     * @param formOfEducation  Form of education. May be null
     * @param semesterEnum     Number of semesters. Not null
     * @param groupAdmin       Admin of group. Not null
     */
    public StudyGroup(Long id, String owner, String name, ZonedDateTime creationDate, long studentsCount, Long expelledStudents,
                      FormOfEducation formOfEducation, Semester semesterEnum, Person groupAdmin, Coordinates coordinates) {
        this.id = id;
        this.owner = owner;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.studentsCount = studentsCount;
        this.expelledStudents = expelledStudents;
        this.formOfEducation = formOfEducation;
        this.semesterEnum = semesterEnum;
        this.groupAdmin = groupAdmin;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    /**
     * @return id
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id Argument id must be greater than 0
     */
    public void setId(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Argument id must be greater than 0");
        } else {
            this.id = id;
        }
    }

    /**
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name Name mustn't be null or empty
     */

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name mustn't be null or empty");
        } else {
            this.name = name;
        }
    }

    /**
     * @return coordinates
     */

    public Coordinates getCoordinates() {
        return coordinates;
    }

    /**
     * @param coordinates Coordinates can't be null...
     */
    public void setCoordinates(Coordinates coordinates) {
        if (coordinates == null) {
            throw new IllegalArgumentException("Coordinates can't be null...");
        } else {
            this.coordinates = coordinates;
        }
    }

    /**
     * @return creationDate
     */
    public ZonedDateTime getCreationDate() {
        return creationDate;
    }

    /**
     * @param creationDate Date of creation can't be null
     */
    public void setCreationDate(ZonedDateTime creationDate) {
        if (creationDate == null) {
            throw new IllegalArgumentException("Date of creation can't be null");
        } else {
            this.creationDate = ZonedDateTime.now();
        }
    }

    /**
     * @return studentsCount
     */
    public long getStudentsCount() {
        return studentsCount;
    }

    /**
     * @param studentsCount Number of students must be greater than 0
     */
    public void setStudentsCount(long studentsCount) {
        if (studentsCount <= 0) {
            throw new IllegalArgumentException("Number of students must be greater than 0");
        } else {
            this.studentsCount = studentsCount;
        }
    }

    /**
     * @return expelledStudents
     */
    public Long getExpelledStudents() {
        return expelledStudents;
    }

    /**
     * @param expelledStudents Number of kicked students must be greater than 0 or not null
     */
    public void setExpelledStudents(Long expelledStudents) {
        if (expelledStudents <= 0 || expelledStudents == null) {
            throw new IllegalArgumentException("Number of kicked students must be greater than 0 or not null");
        } else {
            this.expelledStudents = expelledStudents;
        }
    }

    /**
     * @return formOfEducation
     */
    public FormOfEducation getFormOfEducation() {
        return formOfEducation;
    }

    /**
     * @param formOfEducation Form of students education can't be null
     */
    public void setFormOfEducation(FormOfEducation formOfEducation) {
        if (formOfEducation == null) {
            throw new IllegalArgumentException("Form of students education can't be null");
        } else {
            this.formOfEducation = formOfEducation;
        }
    }

    /**
     * @return semesterEnum
     */
    public Semester getSemesterEnum() {
        return semesterEnum;
    }

    /**
     * @param semesterEnum Number of semesters can not be null
     */
    public void setSemesterEnum(Semester semesterEnum) {
        if (semesterEnum == null) {
            throw new IllegalArgumentException("Number of semesters can not be null");
        } else {
            this.semesterEnum = semesterEnum;
        }
    }

    /**
     * @return groupAdmin
     */
    public Person getGroupAdmin() {
        return groupAdmin;
    }

    /**
     * @param groupAdmin There should be group admin
     */
    public void setGroupAdmin(Person groupAdmin) {
        if (groupAdmin == null) {
            throw new IllegalArgumentException("There should be group admin");
        } else {
            this.groupAdmin = groupAdmin;
        }
    }

    @Override
    public String toString() {
        return "Study group {" +
                "id=" + id +
                ", owner='" + owner + '\'' +
                ", name ='" + name + '\'' +
                ", Coordinates = " + coordinates +
                ", date of creation = " + creationDate +
                ", number of students = " + studentsCount +
                ", number of expelled students = " + expelledStudents +
                ", form of education = " + formOfEducation +
                ", semester = " + semesterEnum +
                ", admin of group = " + groupAdmin +
                '}';
    }

    @Override
    public int compareTo(StudyGroup o) {
        return this.creationDate.compareTo(o.getCreationDate());
    }
}