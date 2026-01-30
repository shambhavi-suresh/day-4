class Student{
    int id;
    String name;
    int age;
    Student(int a,String b,int c){
        id=a;
        name=b;
        age=c;
 }
  Student(int a,int b){
        id=a;
       age=b;
       System.out.println(id+" "+age);
 }
}
 class code9{
    public static void main(String[] args) {
        Student s1=new Student(1,"anvitha",20);
        Student s2=new Student(12,20);
    }
}

 



    
