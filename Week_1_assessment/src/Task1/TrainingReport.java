package Task1;

import java.util.*;

public class TrainingReport {

    List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees){

        this.trainees=trainees;

    }

    public void generateReport(){

        System.out.println("Trainee Details:");

        double maxScore=0;
        String topPerformer="";

        for(Trainee t: trainees){

            t.displayDetails();

            double score=t.calculateProgressScore();

            System.out.println("Progress Score: "+score);
            System.out.println();

            if(score>maxScore){

                maxScore=score;
                topPerformer=t.name;

            }

        }

        System.out.println("Top Performer:");
        System.out.println(topPerformer+" with a score of "+maxScore);

    }

}
