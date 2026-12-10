import java.io.*;

class Staff {
    String name;
    String address;
    int code;

    void setStaff(String name, String address, int code) {
        this.name = name;
        this.address = address;
        this.code = code;
    }

    void showStaff() {
        System.out.println("Name = " + this.name);
        System.out.println("Address = " + this.address);
        System.out.println("Code = " + this.code);
    }
}

class Teacher extends Staff {
    String subject;
    String standard;

    void setTeacher(String name, String address, int code, String subject, String standard) {
        super.setStaff(name, address, code);
        this.subject = subject;
        this.standard = standard;
    }

    void showTeacher() {
        showStaff();
        System.out.println(name + " teaches " + subject);
        System.out.println(name + " teaches to " + standard + " grade");
    }
}

class Typist extends Staff {
    int speed;

    void setTypist(String name, String address, int code, int speed) {
        super.setStaff(name, address, code);
        this.speed = speed;
    }

    void showTypist() {
        showStaff();
        System.out.println("Speed of " + name + " is " + speed + "wpm.");
    }
}

class Officer extends Staff {
    String grade;

    void setOfficer(String name, String address, int code, String grade) {
        super.setStaff(name, address, code);
        this.grade = grade;
    }

    void showOfficer() {
        showStaff();
        System.out.println("Grade = " + grade);
    }
}

class Regular extends Typist {
    double basicPay;

    void setRegular(String name, String address, int code, double bp) {
        super.setStaff(name, address, code);
        this.basicPay = bp;
    }

    void showRegular() {
        showStaff();
        showTypist();
        System.out.println("Basic pay is " + basicPay);
    }
}

class AdHoc extends Typist {
    double basicPay;

    void setRegular(String name, String address, int code, double bpay) {
        super.setStaff(name, address, code);
        this.basicPay = bpay;
    }

    void showRegular() {
        showStaff();
        showTypist();
        System.out.println("Basic pay is " + basicPay);
    }
}

public class Inheritance {
    public static void main(String[] args) throws IOException {
        Teacher t = new Teacher();
        t.setTeacher("Mrs. Sharma", "Pune", 1, "Java", "FE D");
        System.out.println("------------Teacher------------");
        t.showTeacher();

        Typist ty = new Typist();
        ty.setTypist("Mr Patel", "Mumbai", 10, 100);
        System.out.println("------------Typist------------");
        ty.showTypist();

        Officer o = new Officer();
        o.setOfficer("Mr Roy", "Delhi", 98, "A");
        System.out.println("------------Officer------------");
        o.showOfficer();
    }
}
