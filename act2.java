import java.util.Scanner;
public class act2 {

    public static Candidate getCandidateDetails() throws invalidInternException {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Candidate DEtails: ");
        System.out.println("Enter Candidate Name: ");
        String name = sc.nextLine();
        System.out.println("Enter a perc in 12th:");
        float perc = sc.nextFloat();
        if (perc < 50) {
            throw new invalidInternException("Invalid Perc Exception: Candidate is not eligible for internship. less then 50%");
        }
        else {
            Candidate obj = new Candidate();
            obj.setName(name);
            obj.setPerc(perc);
            return obj;
    }
}
    public static void main(String[] args) {
        System.out.println("welcome to interhiring tool");
        try {
            Candidate obj= getCandidateDetails();
            System.out.println("registraion successful");
        } catch (invalidInternException e) {
            System.out.println(e.getMessage());
        }

    }
}
