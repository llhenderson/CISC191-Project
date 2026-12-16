import java.util.ArrayList;
import java.util.HashMap;
public class EnemyCreation {
    ArrayList<EnemyCombatant> listOfEnemies = new ArrayList<>();
    EnemyCreation(){
        ArrayList<Attacks> listOfAttacks = new AttacksCreation().getListOfAttacks();
        EnemyCombatant enemylevel1 = new EnemyCombatant("Varkesh", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(0));
            add(listOfAttacks.get(3));
            add(listOfAttacks.get(9));
            add(listOfAttacks.get(13));
        }},new HashMap<String,Double>(){{
            put("Health", 65.0);
            put("Power", 0.75);
            put("Defense", 0.50);
            put("level",1.0);
            put("Experience", 70.0);
        }}
        );
        listOfEnemies.add(enemylevel1);

        EnemyCombatant enemylevel2 = new EnemyCombatant("Krazik", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(0));
            add(listOfAttacks.get(3));
            add(listOfAttacks.get(9));
            add(listOfAttacks.get(13));
        }},new HashMap<String,Double>(){{
            put("Health", 75.0);
            put("Power", 0.85);
            put("Defense", 0.60);
            put("level",2.0);
            put("Experience",100.0);
        }}
        );
        listOfEnemies.add(enemylevel2);

        EnemyCombatant enemylevel3 = new EnemyCombatant("Zha'Korr", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(6));
            add(listOfAttacks.get(13));
            add(listOfAttacks.get(14));
            add(listOfAttacks.get(17));
        }},new HashMap<String,Double>(){{
            put("Health", 85.0);
            put("Power", 0.95);
            put("Defense", 0.70);
            put("level",3.0);
            put("Experience", 200.0);
        }}
        );
        listOfEnemies.add(enemylevel3);

        EnemyCombatant secondEnemyLevel2 = new EnemyCombatant("Xel'Thar", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(0));
            add(listOfAttacks.get(3));
            add(listOfAttacks.get(9));
            add(listOfAttacks.get(13));
        }},new HashMap<String,Double>(){{
            put("Health", 75.0);
            put("Power", 0.85);
            put("Defense", 0.60);
            put("level",2.0);
            put("Experience", 150.0);
        }}
        );
        listOfEnemies.add(secondEnemyLevel2);
        EnemyCombatant thirdEnemyLevel2 = new EnemyCombatant("Xel'Thar", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(0));
            add(listOfAttacks.get(3));
            add(listOfAttacks.get(9));
            add(listOfAttacks.get(13));
        }},new HashMap<String,Double>(){{
            put("Health", 75.0);
            put("Power", 0.85);
            put("Defense", 0.60);
            put("level",2.0);
            put("Experience", 150.0);
        }}
        );
        listOfEnemies.add(thirdEnemyLevel2);

        Boss finalBoss = new Boss("Vaelthas", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(18));
            add(listOfAttacks.get(19));
            add(listOfAttacks.get(20));
            add(listOfAttacks.get(21));
        }}, new HashMap<String, Double>()
        {{
            put("Health", 90.0);
            put("Power", 0.98);
            put("Defense", 0.75);
            put("level", 10.0);
            put("Experience", 350.0);
        }}
        );
        listOfEnemies.add(finalBoss);
    }
    public ArrayList<EnemyCombatant> getListOfEnemies(){
        return listOfEnemies;
    }
}