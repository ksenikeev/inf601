package ru.itis.inf602.lab1_15;

public enum Gender {
    Male, // Экземпляр Gender
    Female; // Экземпляр Gender

    public String value() {
        if (this.equals(Gender.Male)) {
            return "Мужской";
        } else {
            return "Женский";
        }
    }
}


/*
public class Gender {
    public static Gender Male = new Gender();
    public static Gender Female = new Gender();
}
*/


