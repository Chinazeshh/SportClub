public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", 22);
        Sport boxing = new Sport("Boxing", 10);
        Sport volleyball = new Sport("Volleyball", 12);
        Sport mma = new Sport("MMA", 10);
        Sport sambo = new Sport("Sambo", 10);

        FootballPlayers a1 = new FootballPlayers("Ronaldo", 40, football, 950, "Central Forward");
        MmaFighters a2 = new MmaFighters("Liddel", 56, mma, "21-9-0", "Light Heavyweight"); //not available after we use abstract class
        FootballPlayers a3 = new FootballPlayers("Satpaev", 17, football, 300, "Left Forward");
        MmaFighters a4 = new MmaFighters("Sharabutdin", 31, mma, "16-1-0", "Middleweight");
        MmaFighters a5 = new MmaFighters("Merab", 34, sambo, "21-5-0", "Featherweight");


        Athlete[] athletes = { a1, a2, a3, a4, a5 };

        SportsClub club = new SportsClub("Astana academy", athletes);
        club.printAllAthletes();

        System.out.println("\nAGE CHECK");

        if (a1.getAge() >= 18) {
            System.out.println(a1.getName() + " is adult.");
        } else {
            System.out.println(a1.getName() + " is under 18.");
        }
        if (a3.getAge() >= 18) {
            System.out.println(a3.getName() + " is adult.");
        } else {
            System.out.println(a3.getName() + " is under 18.");
        }
        club.sortByAge();
        club.filterBySport("mma");
    }
}





