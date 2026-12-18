public class Main{
    public static void main(String[] args){
        Program pushDay = new Program("Push Day");

        pushDay.addExercise(new ProgramExercise("Bench Press", 4, 8, 90));
        pushDay.addExercise(new ProgramExercise("Shoulder Press", 3, 10, 60));
        pushDay.addExercise(new ProgramExercise("Tricep Dips", 3, 12, 45));

        pushDay.printProgram();
        System.out.println(pushDay.getTotalRestSeconds());
    }
}