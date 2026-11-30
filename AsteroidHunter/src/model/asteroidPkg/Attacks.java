public class Attacks {
    private String name;
    private double damage;
    private double critProbability;
    
    public Attacks(String name, double damage, double critProbability) {
        this.name = name;
        this.damage = damage;
        this.critProbability = critProbability;
    }
    public double getDamage() {
        return damage;
    }
    public String getName() {
        return name;
    }
    public double getCritProbability(){
        return critProbability;
    }
}