public class User {
    private String name;
    private Integer age;

    User(String name, Integer age){
        this.name = name;
        this.age = age;
    };

    void hello(){
        System.out.printf("hi i am %s and i am %d years old", this.name , this.age);
    }
}