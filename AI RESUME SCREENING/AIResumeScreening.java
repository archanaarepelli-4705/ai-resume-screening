import java.util.*;

public class AIResumeScreening {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========= AI RESUME SCREENING SYSTEM =========");

        System.out.print("Enter Candidate Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Email : ");
        String email = sc.nextLine();

        System.out.print("Enter Qualification : ");
        String qualification = sc.nextLine();

        System.out.print("Enter Years of Experience : ");
        int experience = sc.nextInt();
        sc.nextLine();

        System.out.println("\nEnter Resume Skills (Separate by Space)");
        String resume = sc.nextLine().toLowerCase();

        String[] requiredSkills = {
                "java",
                "spring",
                "mysql",
                "html",
                "css",
                "javascript",
                "git",
                "oop"
        };

        int matchedSkills = 0;

        System.out.println("\n========== MATCHED SKILLS ==========");

        for (String skill : requiredSkills) {

            if (resume.contains(skill)) {
                System.out.println(skill + "  --> Matched");
                matchedSkills++;
            } else {
                System.out.println(skill + "  --> Missing");
            }
        }

        int skillScore = (matchedSkills * 100) / requiredSkills.length;

        int experienceScore = 0;

        if (experience >= 5)
            experienceScore = 20;
        else if (experience >= 2)
            experienceScore = 15;
        else if (experience >= 1)
            experienceScore = 10;
        else
            experienceScore = 5;

        int finalScore = skillScore + experienceScore;

        if (finalScore > 100)
            finalScore = 100;

        System.out.println("\n========== SCREENING REPORT ==========");
        System.out.println("Candidate Name      : " + name);
        System.out.println("Email               : " + email);
        System.out.println("Qualification       : " + qualification);
        System.out.println("Experience          : " + experience + " Years");
        System.out.println("Matched Skills      : " + matchedSkills);
        System.out.println("Skill Score         : " + skillScore + "%");
        System.out.println("Experience Score    : " + experienceScore);
        System.out.println("Final ATS Score     : " + finalScore + "%");

        if (finalScore >= 80) {
            System.out.println("Status : SHORTLISTED");
            System.out.println("Congratulations! Candidate selected for Interview.");
        } else if (finalScore >= 60) {
            System.out.println("Status : UNDER REVIEW");
            System.out.println("Candidate needs manual verification.");
        } else {
            System.out.println("Status : REJECTED");
            System.out.println("Candidate does not meet the required criteria.");
        }

        System.out.println("\n========= END OF REPORT =========");

        sc.close();
    }
}