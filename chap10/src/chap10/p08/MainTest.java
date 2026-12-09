package chap10.p08;

public class MainTest {

    public static void main(String[] args) {

        // 1. Human 객체 생성 및 출력
        Human human = new Human("홍길동", 40);

        human.setName("저길동");
        human.setAge(50);

        human.eat();
        human.sleep();

        System.out.printf("%s\n", human);


        // 2. Student 객체 생성 및 출력
        Student student = new Student(10, "저길동", 30);

        System.out.printf("%s\n", student);

        student.setStudentId(20);
        student.setName("수길동");
        student.setAge(40);

        student.eat();
        student.sleep();

        System.out.printf("%s\n", student);


        // 3. Worker 객체 생성 및 출력
        Worker worker = new Worker(10, "오길동", 50);

        worker.setWorkerId(30);
        worker.setName("고길동");
        worker.setAge(45);

        worker.eat();
        worker.sleep();

        System.out.printf("%s\n", worker);
    }
}