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
            System.out.println(athletes[i]);
        }
    }

    public void searchAthlete(String name){
        System.out.println("\n--- SEARCH: " + name + " ---");
        boolean found = false;
        for (Athlete a : athletes) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println("Find! " + a);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Result");
        }
    }

    public void filterBySport(String sportName) {
        System.out.println("\n--- filter: only " + sportName + " ---");

        for (Athlete a : athletes) {
            if (a.getSport().getName().equalsIgnoreCase(sportName)) {
                System.out.println(a);
            }
        }
    }

    public void sortByAge() {
        System.out.println("\n--- sort by age (Bubble Sort) ---");
        for (int i = 0; i < athletes.length - 1; i++) {
            for (int j = 0; j < athletes.length - i - 1; j++) {
                if (athletes[j].getAge() > athletes[j+1].getAge()) {
                    Athlete temp = athletes[j];
                    athletes[j] = athletes[j+1];
                    athletes[j+1] = temp;
                }
            }
        }
        printAllAthletes();
    }
}

