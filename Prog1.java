//constructor
class Application{
    int rollno=0;
    int mark=0;
    String name="hello";
    Application(int r,int m,String n){
        this.rollno=r;
        this.mark=m;
        this.name=n;
    System.out.println(r);
    System.out.println(m);
    System.out.println(n);

    }
}

public class Prog1 {
    public static void main(String[] args) {
        Application a1=new Application(25,12,"helloworld");
    
    }
}
