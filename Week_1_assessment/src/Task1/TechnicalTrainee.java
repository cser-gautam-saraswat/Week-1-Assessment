package Task1;

public class TechnicalTrainee extends Trainee{

    int modulesCompleted;

    public TechnicalTrainee(String id,String name,String trainingType,int modulesCompleted){

        super(id,name,trainingType);
        this.modulesCompleted=modulesCompleted;

    }

    public double calculateProgressScore(){

        return modulesCompleted*10;

    }

}
