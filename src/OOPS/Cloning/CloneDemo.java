package OOPS.Cloning;

public class CloneDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        // Here we can see when we use the .clone() it actually clones all the variables not the
        // objects and thus here when s2 changes the passportNumber the s1 passportNumber also changes
        // This is an example of Shallow Cloning.
        // In deep cloning we apply the cloning to each and every objheect references present to make sure we get the copy
        // of those as done by implementing Cloneable in Passport class and make sure to appy the cloning to student for this passport
        // and return the clone

//        Passport passport = new Passport("779456145");
//        Student s1 = new Student("Gaurav", passport);
//        Student s2 = (Student) s1.clone();
//        s2.name = "Saurabh";
//        s2.passport.passportNumber = "123456789";
//        System.out.println(s1.name + " " + s1.passport.passportNumber);

        Passport passport = new Passport("779456145");
        Student s1 = new Student("Gaurav", passport);
        Student s2 = (Student) s1.clone();
        s2.name = "Saurabh";
        s2.passport.passportNumber = "123456789";
        System.out.println(s1.name + " " + s1.passport.passportNumber);

    }

}

class Student implements Cloneable {
    public String name;

    public Passport passport;

    public Student(String name, Passport passport) {
        this.name = name;
        this.passport =  passport;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Student student = (Student) super.clone();
        student.passport = (Passport) passport.clone();
        return  student;
    }
}

class Passport implements Cloneable {
    String passportNumber;

    public Passport(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
