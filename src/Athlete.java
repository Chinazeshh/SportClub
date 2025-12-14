public class Athlete {
    private String name;
    private int age;
    private Sport sport;


    public Athlete(String name, int age, Sport sport) {
        this.name = name;
        this.age = age;
        this.sport = sport;
    }
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Sport getSport() {
        return sport;
    }

    public void printInfo() {
        System.out.println(
                "Athlete: " + name + ", Age: " + age + ", Sport: " + sport.getName()
        );
    }



}

