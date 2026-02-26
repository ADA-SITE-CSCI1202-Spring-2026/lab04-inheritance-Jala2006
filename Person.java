package week06;

public class Person {
    private String firstName;
    private String lastName;
    private String gender;

    public Person( String firstName, String lastName, String gender) {
        this.firstName=firstName;
        this.lastName=lastName;
        this.gender=gender;
    }
     public Person() {
        this.firstName="";
        this.lastName="";
        this.gender="";
    }
    public String getFirtName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }
    public String getGender(){
        return gender;
    }

    public void setFirstName(String firstName){
        this.firstName=firstName;
    }

    public void setLastNmae(String lastName){
        this.lastName=lastName;
    }
    public void setGender(String gender){
        this.gender=gender;
    }
     @Override
    public String toString() {
        return "Person [firstName=" + firstName + ", lastName=" + lastName + ", gender=" + gender + "]";
    }
    public boolean equals(Person p) {
        if (p == null)
            return false;
        return this.firstName.equals(p.firstName) && this.lastName.equals(p.lastName) && this.gender.equals(p.gender);
    }

    public class Teacher extends Person {

    private String department;
    private String[] courses;

    public Teacher(String firstName, String lastName, String gender, String department, String[] courses) {
        super(firstName, lastName, gender); 
        this.department = department;
        this.courses = courses;
    }
    public Teacher() {
        super();
        this.department = "";
        this.courses = new String[0];
    }
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    public String[] getCourses() {
        return courses;
    }

    public void setCourses(String[] courses) {
        this.courses = courses;
    }
    @Override
    public String toString() {
        String courseList = String.join(", ", courses);
        return super.toString() + ", Teacher [department=" + department + ", courses=" + courseList + "]";
    }

    public boolean equals(Teacher t) {
        if (t == null) return false;
        if (!super.equals(t)) return false; 

        if (!this.department.equals(t.department)) return false;

        if (this.courses.length != t.courses.length) return false;
        for (int i = 0; i < this.courses.length; i++) {
            if (!this.courses[i].equals(t.courses[i])) return false;
        }

        return true;
    }
}
}
