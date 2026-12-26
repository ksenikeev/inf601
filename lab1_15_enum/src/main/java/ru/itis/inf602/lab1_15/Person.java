package ru.itis.inf602.lab1_15;

public class Person {
    private String fio;
    private Gender gender;// boolean byte  String M М Male Муж ...

    public Person() { }

    public Person(String fio, Gender gender) {
        this.fio = fio;
        this.gender = gender;
    }

    public String getFio() {
        return fio;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }
}
