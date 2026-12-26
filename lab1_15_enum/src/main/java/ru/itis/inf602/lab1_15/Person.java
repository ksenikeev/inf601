package ru.itis.inf602.lab1_15;

public class Person {
    private String lastName;
    private String firstName;
    private String middleName;

    //Пол boolean, byte String: М Ж Муж Жен Мужской MF
    private Gender gender;

    public Person() {}

    public Person(String lastName, String firstName, String middleName, Gender gender) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.gender = gender;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }
}
