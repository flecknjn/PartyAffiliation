import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("What is your party affiliation (D,R, or I): ");

        String partyAffil = in.nextLine();

        if(Objects.equals(partyAffil, "D")){
            System.out.println("You get a Democratic Donkey!");
        }
        else if (Objects.equals(partyAffil, "R")){
            System.out.println("You get a Republican Elephant!");
        }
        else if (Objects.equals(partyAffil, "I")){
            System.out.println("You get an Independent Man!");
        }
        else{
            System.out.println("You are Other! How unique!");
        }
    }
}