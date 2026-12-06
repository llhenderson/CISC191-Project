public class Skill {
    private String name;
    private double successProb;
    private double effect;
    private String stat;

    public Skill(String name,double successProb,double effect,String stat){
        this.name = name;
        this.successProb = successProb;
        this.effect = effect;
        this.stat = stat;
        
    }

    public String getName(){
        return name;
    }
    public double getSuccessProb() {
        return successProb;
    }
    public double getEffect() {
        return effect;
    }

    public String getStat() {
        return stat;
    }
}