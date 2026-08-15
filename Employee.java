package Comparable;



public class Employee implements Comparable<Employee>{
    int id;

    String s;

    public Employee(int id , String s){
        this.id = id;
        this.s = s;
    }

    public int compareTo(Employee e){
        if(this.id == e.id){
            return 0;
        }else if(this.id > e.id){
            return 1;
        }
        else{
            return -1;
        }

    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, "sana");
        Employee e2 = new Employee(103,"sanju");

         Employee e3 = new Employee(105,"ram");
          Employee e4 = new Employee(101,"veeera");

        System.out.println(e1.compareTo(e4));  // 0

        System.out.println(e1.compareTo(e3)); // -1 

        System.out.println(e3.compareTo(e2)); // +1

    }

}
  //comparable code