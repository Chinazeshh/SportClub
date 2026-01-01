public class Sport {
    private String name;
    private int athletes_number;

    public Sport(String name, int athletes_number){
        this.name = name;
        this.athletes_number = athletes_number;
    }
    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public int getAthletes_number() {

        return athletes_number;
    }

    public void setAthletes_number(int athletes_number) {

        this.athletes_number = athletes_number;
    }

    public void printInfo() {
        System.out.println("Sport: " + name + ", Max athletes: " + athletes_number);
    }


}


