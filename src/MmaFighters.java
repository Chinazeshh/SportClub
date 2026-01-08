public class MmaFighters extends Athlete {
    private String record;
    private String weightClass;


    public MmaFighters(String name, int age, Sport sport, String Record, String WeightClass) {
        super(name, age, sport);
        this.record = Record;
        this.weightClass = WeightClass;
    }

    public String getRecord() {
        return record;
    }

    public String getWeightClass() {
        return weightClass;
    }

    @Override
    public String toString() {

        return super.toString() + ", Record: " + record + ", Weight Class: " + weightClass;
    }



}