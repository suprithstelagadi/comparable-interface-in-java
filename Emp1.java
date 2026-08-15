package Comparable;

import java.util.ArrayList;
import java.util.Collections;

public class Emp1  implements Comparable<Emp1>{    // comparable  - code sorting ...

    int id; String name ; double sal ;

    public Emp1(int id , String name , double sal){
        this.id = id;
        this.name = name;
        this.sal = sal;
    }

    public int compareTo(Emp1 e){
        // if(this.id == e.id){
        //     return 0;
        // }
        // else if(this.id < e.id){
        //    return -1;
        // }
        // else{
        //     return 1;
        // }


       return this.id - e.id;   // ascending 

     //  return (this.id - e.id) * -1;  // desc


    }

    public static void main(String[] args) {
        ArrayList<Emp1> al = new ArrayList<>();

        Emp1 e = new Emp1(1, "sana", 20000);
         Emp1 e1 = new Emp1(3, "sam", 30000);
          Emp1 e3 = new Emp1(8, "sa", 9000);
           Emp1  e5 = new Emp1(5, "raj", 80000);
            Emp1 e6 = new Emp1(10, "annni", 21000);  

            al.add(e6); 
            al.add(e1);
            al.add(e);  
            al.add(e3);  
            al.add(e5);


            for(Emp1  x:al){
                System.out.println(x.id +" "+x.name+" "+x.sal);
            }

            System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");

            Collections.sort(al);
            for(Emp1  w:al){
                System.out.println(w.id +" "+w.name+" "+w.sal);
            }
    }
    
}
