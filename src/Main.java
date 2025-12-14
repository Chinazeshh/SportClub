public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", 22);
        Sport boxing = new Sport("Boxing", 10);

        Athlete a1 = new Athlete("Ronaldo", 40, football);
        Athlete a2 = new Athlete("Ferguson", 21, boxing);
        Athlete a3 = new Athlete("Satpaev", 17, football);


        Athlete[] athletes = { a1, a2, a3 };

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
    }
}





