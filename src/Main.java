import java.util.*;
class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        System.out.println("===Welcome to Student Registration Form===");
        System.out.println("how many student you want register");
        int number = sc.nextInt();

        ArrayList<Student> students = new ArrayList<>();

        for(int i=0; i<number; i++){
            sc.nextLine();
            System.out.println("Enter the student "+(i+1)+" details");
            System.out.println("Enter the Student name");
            String name = sc.nextLine();
            System.out.println("Enter the roll_no");
            int roll_no = sc.nextInt();
            System.out.println("Enter the math scores");
            int math = sc.nextInt();
            System.out.println("Enter the science scores");
            int science = sc.nextInt();
            System.out.println("Enter the social scores");
            int social = sc.nextInt();
            System.out.println("Enter the kannada scores");
            int kannada = sc.nextInt();
            students.add(new Student(name, roll_no, math, science, social, kannada));
        }

        System.out.println("\n================ STUDENT REPORT ================");

        System.out.printf("%-15s %-10s %-8s %-10s %-8s %-10s %-10s%n",
                "NAME", "ROLLNO", "MATH", "SCIENCE",
                "SOCIAL", "KANNADA", "AVERAGE");

        System.out.println("--------------------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-15s %-10d %-8d %-10d %-8d %-10d %-10.2f%n",
                    s.name,
                    s.roll_no,
                    s.math,
                    s.science,
                    s.social,
                    s.kannada,
                    s.getAverage());
        }
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for(Student s : students){

            if(s.getAverage() > highest.getAverage()){
                highest = s;
            }

            if(s.getAverage() < lowest.getAverage()){
                lowest = s;
            }
        }

        System.out.println("\n===== TOPPER DETAILS =====");
        System.out.println("Name : " + highest.name);
        System.out.println("Average : " + highest.getAverage());

        System.out.println("\n===== LOWEST SCORER DETAILS =====");
        System.out.println("Name : " + lowest.name);
        System.out.println("Average : " + lowest.getAverage());
    }
}