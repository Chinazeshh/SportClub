import java.util.Objects;

public abstract class Athlete {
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

    @Override
    public String toString() {
        return "Athlete: " + name + ", Age: " + age + ", Sport: " + (sport != null ? sport.getName() : "None");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Athlete athlete = (Athlete) o;
        return age == athlete.age && Objects.equals(name, athlete.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}







