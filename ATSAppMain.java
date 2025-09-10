package JavaAssignment1;
import java.util.*;

public class ATSAppMain {
    public static void main(String[] args) {
        ATSService service = new ATSService();

        Job j1 = service.addJob("Java Developer", "IT", "Bangalore");
        Job j2 = service.addJob("HR Manager", "HR", "Mumbai");

        Applicant a1 = service.createTechApplicant("Bharath S.", "bharath@gmail.com", 4,
                Arrays.asList("Java", "Spring", "SQL"), "Java Developer",
                Arrays.asList("Java", "Python"), true);

        Applicant a2 = service.createTechApplicant("Priya S.", "priya@gmail.com", 1,
                Arrays.asList("HTML", "CSS"), "UI Developer",
                Arrays.asList("JavaScript"), false);

        Applicant a3 = service.createNonTechApplicant("Karan M.", "karan@gmail.com", 6,
                Arrays.asList("Recruitment", "Onboarding"), "HR Manager", "HR", true);

        Application ap1 = service.apply(a1, j1);
        Application ap2 = service.apply(a2, j1);
        Application ap3 = service.apply(a3, j2);

        System.out.println("Initial Applications:");
        service.listApplications();
        service.runScreening(j1.getJobId());
        List<Application> ranked = service.rankByScore(j1.getJobId());
        System.out.println("\nTop candidate for Java Developer: " + ranked.get(0).getApplicant().getName() +
                " score=" + ranked.get(0).getScore());
        
        ranked.get(0).advanceStage(); 
        ranked.get(0).advanceStage(); 
        ranked.get(1).advanceStage(); 
        service.printPipeline(j1.getJobId());

        System.out.println("\nTop candidates for Java Developer:");
        for (Application a : service.rankByScore(j1.getJobId())) {
            System.out.println(a.getApplicant().getName() + " - score=" + a.getScore() + " - stage=" + a.getStage());
        }
        System.out.println("\nSearch applicants with skill 'Java':");
        for (Applicant a : service.searchApplicants("Java")) System.out.println(a);
        System.out.println("\nSearch applicants with >=4 years:");
        for (Applicant a : service.searchApplicants(4)) System.out.println(a);
        System.out.println("\nSearch applicants by keyword 'HR':");
        for (Applicant a : service.searchApplicantsByKeyword("HR")) System.out.println(a);
        System.out.println("\nFinal Applications Status:");
        service.listApplications();
    }
}
