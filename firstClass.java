class employee {
      String name;
      int id;

      employee(String A, int B){

            name = A;
            id = B;
      }
}

public class firstClass {

      public static void main(String[] args) {
              employee emp1 = new employee("Leo das", 500);
              System.out.println("Employee Name: " + emp1.name);
              System.out.println("Employee ID: " + emp1.id);
      }
}
