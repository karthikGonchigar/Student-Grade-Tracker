public class Student {
    String name;
    int roll_no;
    int math;
    int science;
    int social;
    int kannada;

    Student(String name, int roll_no, int math, int science, int social, int kannada){
        this.name = name;
        this.roll_no = roll_no;
        this.math = math;
        this.science = science;
        this.social = social;
        this.kannada = kannada;
    }

    public String toString(){
        return this.name+" "+ this.roll_no+" "+
                this.math+" "+ this.science+" "+
                this.social+" "+ this.kannada;
    }
    double getAverage() {
        return (math + science + social + kannada) / 4.0;
    }

}
