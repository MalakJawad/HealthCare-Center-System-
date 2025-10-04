package application;

public class Person {

    private String fullName;
    private String description;
    private String email;
    private String phoneNumber;
    private String age ;
    private String gender;
    private boolean vaccinated;

    public Person(String fullName, String gender, boolean vaccinated, String description, String email, String phoneNumber, String age) {
        this.fullName = fullName;
        this.description = description ;
        this.email=email;
        this.phoneNumber=phoneNumber;
        this.age = age ;
        this.gender = gender;
        this.vaccinated = vaccinated;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public boolean isVaccinated() {
        return vaccinated;
    }

    public void setVaccinated(boolean vaccinated) {
        this.vaccinated = vaccinated;
    }

    public String getDescription() {
        return description;
    }



    public String getEmail() {
        return email;
    }



    public String getPhoneNumber() {
        return phoneNumber;
    }



    public String getAge() {
        return age;
    }



    public void setDescription(String address) {
        this.description = address;
    }



    public void setEmail(String email) {
        this.email = email;
    }



    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }



    public void setAge(String age) {
        this.age = age;
    }

}

