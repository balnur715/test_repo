import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student studentMustafa = new Student("Name", 18);
        System.out.println(Student.count);

        Student.toTestStaticWithoutObject();

        studentMustafa.setName("Mustafa");
        System.out.println(studentMustafa.getName());

        Student studentAli = new Student();
        System.out.println(Student.count);
        System.out.println(studentAli.count);

        studentMustafa.setAge(18);
        System.out.println(studentMustafa.getAge());
    }
}