package Task1;

import java.util.*;

public class JavaApp {

    public void execute() {

        List<Trainee> trainees = new ArrayList<>();

        trainees.add(new TechnicalTrainee("T01","Amit","Technical",12));
        trainees.add(new SoftSkillTrainee("T02","Neha","Soft Skill",15));
        trainees.add(new TechnicalTrainee("T03","Rohit","Technical",9));
        trainees.add(new SoftSkillTrainee("T04","Sneha","Soft Skill",20));

        TrainingReport report = new TrainingReport(trainees);

        report.generateReport();

    }
}
