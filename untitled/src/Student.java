public class Student {
    // Fields
    private String name;
    private int age;
    private final String group;
    public static int count = 0;

    // Constructors
    public Student() {
        group = "SE-0000";
        count++;
    }

    public Student(String name, int age, String group) {
        this.name = name;
        this.age = age;
        this.group = group;
        count++;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.group = "SE-0000";
        count++;
    }

    // Methods
    public void toStudy() {
        System.out.println(this.name + " is studying");
    }

    public static void toTestStaticWithoutObject() {
        System.out.println("tested");
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGroup() {
        return group;
    }
}