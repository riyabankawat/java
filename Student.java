public class Student{
    String name;
    int id;
    int age;
    String section;
    

    Student(String name , int id , int age , String section){
        this.name = name ;
        this.id = id;
        this.age = age;
        this.section = section;
    }

    public String getName(){   return name;  }
    public int getId(){     return id;   }
    public int getAge(){    return age;  }  
    public String getSection(){ return section;  }

    public String toString(){
        return "Name: " + name + ", ID: " + id + ", Age: " + age + ", Section: " + section;
    }
}