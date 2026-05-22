public class User {
    private String name;
    private Integer age;
    private MemberShip memberShip;

    User(String name, Integer age ,MemberShip memberShip){
        this.name = name;
        this.age = age;
        this.memberShip = memberShip;
    };

    public enum MemberShip {
        Silver, Gold , Platinum , Diamond
    };

    void hello(){
        System.out.printf("hi i am %s and i am %d years old, and i am a %s member", this.name , this.age , this.memberShip);
    };
}