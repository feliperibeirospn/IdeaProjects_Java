public class Aluno {
    public String name;
    public double nota1;
    public double nota2;
    public double nota3;

    public String finalGrade(){
        double sum = nota1 +  nota2 + nota3;
        if(sum >= 60){
            return "Final Grade = "+ sum
                    +"\nPass";
        }else
            return "Final Grade = " +sum
                    +"\nFAILED \n"
                    +"Missing  "+ (60-sum)+" POINTS";


    }

}
