class Person{
    private String Name;
    private int age;
    public String getName(){
        return Name;
 }
 public void SetName(String Name){
    this.Name=Name;
}
public int getage(){
 return age;
 }
 public void Setage(int age){
    this.age=age;
 }
} 
class code11{
    public static void main(String[] args) {
    Person P1=new Person();
    P1.SetName("anvitha");
    P1.Setage(30);
    System.out.println(P1.getName());
System.out.println(P1.getage());
    }

}

