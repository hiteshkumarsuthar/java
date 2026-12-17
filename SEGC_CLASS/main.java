// code 1
import java.util.*;

class Aids {
  String StudentName;
  int RollNo;
  int RegNo;
  int age;
  public Aids(String StudentName, int RollNo, int RegNo, int age) {
    this.StudentName = StudentName;
    this.RollNo = RollNo;
    this.RegNo = RegNo;
    this.age = age;
  }

  public String getStudentName() {
    return StudentName;
  }
  public int getRollNo() {
    return RollNo;
  }
  public int getRegNo() {
    return RegNo;
  }
  public int getage() {
    return age;
  }
}

public class Main {
    public static void main(String[] args) {
        Aids s1 = new Aids("Hitesh", 1150, 21051, 19);
        System.out.println("Student name " + s1.getStudentName());
        System.out.println("Roll No" + s1.getRollNo());
        System.out.println("RegNo" + s1.getRegNo())
        System.out.println("Age" + s1.getage());
    }
}







// code 2
import java.util.*;
class vehicle {
  String model;
  int year;
  String fueltype;
  String vehicleName;

  public vehicle(String model, int year, String fueltype, String vehicleName) {
    this.model = model;
    this.year = year;
    this.fueltype = fueltype;
    this.vehicleName = vehicleName;
  }

  public String getmodel() {
    return model;
  }
  public int getyear() {
    return year;
  }
  public String getfueltype() {
    return fueltype;
  }
  public String getvehicleName() {
    return vehicleName;
  }

}

public class Main {
    public static void main(String[] args) {
      vehicle v1 = new vehicle("i20", 2017, "Petrol", "Hyundai");
      System.out.println("Model : " + v1.getmodel());
      System.out.println("Year : " + v1.getyear());
      System.out.println("Fuel Type : " + v1.getfueltype());
      System.out.println("vehicleName : " + v1.getvehicleName());
    }
}