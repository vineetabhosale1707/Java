
//given marks from 1 to 100 print grade using else if ladder define and document grade ranges

public class grade_calculator {
    public static void main(String[] args) {
        int marks = 60;

        if(marks >=80){
            System.out.println("Grade A");
        }
        else if (marks<80 && marks >= 50){
            System.out.println("Grade B");
        }
        else{
            System.out.println("Grade C");
        }
        
    }
}
