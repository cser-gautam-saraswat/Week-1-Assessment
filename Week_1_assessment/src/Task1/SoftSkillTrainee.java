package Task1;

public class SoftSkillTrainee extends Trainee{

    int sessionsAttended;

    public SoftSkillTrainee(String id,String name,String trainingType,int sessionsAttended){

        super(id,name,trainingType);
        this.sessionsAttended=sessionsAttended;

    }

    public double calculateProgressScore(){

        return sessionsAttended*8;

    }

}
