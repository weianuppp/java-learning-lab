import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentManagementSystemDemo {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.initialize();
        manager.run();
    }
}

class Student implements Comparable<Student> {
    private String studentNumber;
    private String studentName;

    public Student(String studentNumber, String studentName) {
        this.studentNumber = studentNumber;
        this.studentName = studentName;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "学生[学号:" + studentNumber + ", 姓名:" + studentName + "]";
    }

    @Override
    public int compareTo(Student other) {
        int result = studentNumber.compareTo(other.studentNumber);
        return result == 0 ? studentName.compareTo(other.studentName) : result;
    }
}

class StudentManager {
    private final Map<String, Student> students = new HashMap<>();

    public void initialize() {
        students.put("151164413", new Student("151164413", "小明"));
        students.put("151164414", new Student("151164414", "小华"));
        students.put("151164415", new Student("151164415", "小李"));
        students.put("151164416", new Student("151164416", "王二"));
    }

    public void addStudent(Student student) {
        String studentNumber = student.getStudentNumber();
        if (students.containsKey(studentNumber)) {
            System.out.println("添加失败，该学号已存在");
            return;
        }
        students.put(studentNumber, student);
        System.out.println("添加成功");
        System.out.println(student);
    }

    public void deleteStudent(String studentNumber) {
        Student student = students.remove(studentNumber);
        if (student == null) {
            System.out.println("不存在该学生！");
            return;
        }
        System.out.println("学生删除成功！");
        System.out.println("删除的学生信息：" + student);
    }

    public void updateStudent(String studentNumber, Student student) {
        if (!students.containsKey(studentNumber)) {
            System.out.println("不存在该学号");
            return;
        }
        students.put(studentNumber, student);
        System.out.println("修改后的学生信息：" + student);
    }

    public void queryStudent(String studentNumber) {
        Student student = students.get(studentNumber);
        if (student == null) {
            System.out.println("不存在该学生");
            return;
        }
        System.out.println("查询到的学生信息：" + student);
    }

    public void printStudents() {
        Collection<Student> values = students.values();
        System.out.println("所有学生信息如下：");
        for (Student student : values) {
            System.out.println(student);
        }
    }

    public void run() {
        System.out.println("=======学生管理系统========");
        System.out.println("1. 添加学生");
        System.out.println("2. 删除学生");
        System.out.println("3. 修改学生信息");
        System.out.println("4. 查看学生信息");
        System.out.println("5. 显示所有信息");
        System.out.println("6. 退出系统");
        System.out.println("=========================");
        System.out.print("请选择1~6:");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> {
                System.out.println("请输入学号:");
                String studentNumber = scanner.next();
                System.out.println("请输入姓名:");
                String studentName = scanner.next();
                addStudent(new Student(studentNumber, studentName));
            }
            case 2 -> {
                System.out.println("请输入学号:");
                deleteStudent(scanner.next());
            }
            case 3 -> {
                System.out.println("请输入学号:");
                String studentNumber = scanner.next();
                System.out.println("请输入姓名:");
                String studentName = scanner.next();
                updateStudent(studentNumber, new Student(studentNumber, studentName));
            }
            case 4 -> {
                System.out.println("请输入学号:");
                queryStudent(scanner.next());
            }
            case 5 -> printStudents();
            case 6 -> System.out.println("退出系统");
            default -> System.out.println("无效选项");
        }
    }
}
