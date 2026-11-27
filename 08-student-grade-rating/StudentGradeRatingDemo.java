public class StudentGradeRatingDemo {
    public static void main(String[] args) {
        Student[] students = {
                new Undergraduate("张三"),
                new Undergraduate("李四"),
                new Postgraduate("王五")
        };

        int[] scores = {70, 80, 90};
        for (Student student : students) {
            student.courses = scores;
            student.calculateGrade();
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

abstract class Student {
    protected final int courseCount = 3;
    protected String type;
    protected String name;
    protected int[] courses;
    protected String courseGrade;

    public abstract void calculateGrade();

    protected int calculateAverage() {
        int sum = 0;
        for (int i = 0; i < courseCount; i++) {
            sum += courses[i];
        }
        return sum / courseCount;
    }

    protected String rate(int average) {
        if (average >= 80 && average <= 100) {
            return "优秀";
        } else if (average >= 70) {
            return "良好";
        } else if (average >= 60) {
            return "一般";
        } else if (average >= 50) {
            return "及格";
        }
        return "不及格";
    }

    @Override
    public String toString() {
        return "Student [type=" + type + ", name=" + name + ", courseGrade=" + courseGrade + "]";
    }
}

class Undergraduate extends Student {
    public Undergraduate(String name) {
        this.name = name;
    }

    @Override
    public void calculateGrade() {
        type = "本科生";
        courseGrade = rate(calculateAverage());
    }
}

class Postgraduate extends Student {
    public Postgraduate(String name) {
        this.name = name;
    }

    @Override
    public void calculateGrade() {
        type = "研究生";
        courseGrade = rate(calculateAverage());
    }
}
