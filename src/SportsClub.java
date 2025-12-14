public class SportsClub {
    private String clubName;
    private Athlete[] athletes;

    public SportsClub(String clubName, Athlete[] athletes) {
        this.clubName = clubName;
        this.athletes = athletes;
    }


    public void printAllAthletes() {
        System.out.println("Sports Club: " + clubName);

        for (int i = 0; i < athletes.length; i++) {
            athletes[i].printInfo();
        }
    }

}

