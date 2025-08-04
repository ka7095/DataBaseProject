public class YouTubeUser {



    String email, password, firstName, lastName;

    int age;

    

    public YouTubeUser() {

    }

    public YouTubeUser(String email) {

        this.email = email;

    }
    

    public YouTubeUser(String firstName, String lastName, String username, int age, String password) {

        this.email = username;

        this.password = password;

        this.firstName = firstName;

        this.lastName = lastName;

        this.age = age;

    }



	public String getemail() {

        return email;

    }



    public void setUsername(String email) {

        this.email = email;

    }



    public String getPassword() {

        return password;

    }



    public void setPassword(String password) {

        this.password = password;

    }



    public String getFirstName() {

        return firstName;

    }



    public void setFirstName(String firstName) {

        this.firstName = firstName;

    }



    public String getLastName() {

        return lastName;

    }



    public void setLastName(String lastName) {

        this.lastName = lastName;

    }



    public int getAge() {

        return age;

    }



    public void setAge(int age) {

        this.age = age;

    }

}