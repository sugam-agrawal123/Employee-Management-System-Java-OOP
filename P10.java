class Per{
    private String name;
    Per(String s){
        setName(s);
    }
    public void setName(String s){
        name=s;
    }
    public String getName(){
        return name;
    }
    public void display(){
        System.out.println("Name of person "+name);
    }
}
class Staff extends Per{
    private int sld;
    Staff(String name, int sld){
        super(name);
        setSld(sld);
    }
    public int setSld(){
        return sld;
    }
    public void setSld(int sld){
        this.sld=sld;
    }
    public void display(){
        super.display();
        System.out.println("Staff id is= "+sld);
    }
}
class Temp extends Staff{
    private int days;
    private int hours;
    Temp(String sname,int id, int days, int hours){
        super(sname,id);
        this.days=days;
        this.hours=hours;
    }
    public int Salary(){
        int salary = days*hours*50;
        return salary;
    }
    public void display(){
        super.display();
        System.out.println("no. of days = "+ days);
        System.out.println("no. of hours = "+ hours);
        System.out.println("total salary= "+ Salary());
    }
}
class P10{
    public static void main(String[] args) {
        Temp ts= new Temp("xyz",999,10,8);
        ts.display();
    }
}