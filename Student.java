public class Student {

    void study() {
        System.out.println("Student is studying general subjects");
    }

    public static void main(String[] args) {

        Student s1 = new EngineeringStudent();
        Student s2 = new MedicalStudent();

        s1.study();
        s2.study();
    }
}

class EngineeringStudent extends Student {

    void study() {
        System.out.println("Engineering Student studies coding and math");
    }
}

class MedicalStudent extends Student {

    void study() {
        System.out.println("Medical Student studies biology and anatomy");
    }
}