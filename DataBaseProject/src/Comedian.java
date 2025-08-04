public class Comedian {

    String firstname, lastname, name, birthplace;


    public Comedian() {
    }

    public Comedian(String firstname, String lastname, String name, String birthplace) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.name = name;
        this.birthplace = birthplace;
    }
    
    public Comedian(String name) {
        this.name = name;

    }


    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthplace() {
        return birthplace;
    }

    public void setBirthplace(String birthplace) {
        this.birthplace = birthplace;
    }


}