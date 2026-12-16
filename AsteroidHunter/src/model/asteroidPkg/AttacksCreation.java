import java.util.ArrayList;
public class AttacksCreation{
    ArrayList<Attacks> list_of_attacks = new ArrayList<>();

    AttacksCreation(){
        //used ChatGPT to generate attacks 
        list_of_attacks.add(new Attacks("Laser Blast",20.0,.3));
        list_of_attacks.add(new Attacks("Dagger Slash", 30.0, .2));
        list_of_attacks.add(new Attacks("Grenade Throw", 40.0, .1));
        list_of_attacks.add(new Attacks("Plasma Burst", 22.0, 0.25));
        list_of_attacks.add(new Attacks("Ion Cannon", 35.0, 0.15));
        list_of_attacks.add(new Attacks("Pulse Rifle", 18.0, 0.35));
        list_of_attacks.add(new Attacks("Railgun Shot", 50.0, 0.10));
        list_of_attacks.add(new Attacks("Rocket Strike", 45.0, 0.12));
        list_of_attacks.add(new Attacks("EMP Blast", 28.0, 0.20));
        list_of_attacks.add(new Attacks("Energy Katana", 32.0, 0.30));
        list_of_attacks.add(new Attacks("Meteor Punch", 38.0, 0.18));
        list_of_attacks.add(new Attacks("Cryo Beam", 24.0, 0.28));
        list_of_attacks.add(new Attacks("Nanobot Swarm", 26.0, 0.22));
        list_of_attacks.add(new Attacks("Gravity Spike", 42.0, 0.14));
        list_of_attacks.add(new Attacks("Solar Flare", 55.0, 0.08));
        list_of_attacks.add(new Attacks("Chain Lightning", 34.0, 0.24));
        list_of_attacks.add(new Attacks("Phase Strike", 29.0, 0.33));
        list_of_attacks.add(new Attacks("Missile Volley", 48.0, 0.11));

        // List of Boss's Attacks
        list_of_attacks.add(new Attacks("Nova Burst", 40.0, 0.35));
        list_of_attacks.add(new Attacks("Dimensional Collapse", 65.0, 0.06));
        list_of_attacks.add(new Attacks("Cosmic Storm", 47.0, 0.29));
        list_of_attacks.add(new Attacks("Void Descent", 33.0, 0.25));
    }

    public ArrayList<Attacks> getListOfAttacks(){
        return list_of_attacks;
    }
}