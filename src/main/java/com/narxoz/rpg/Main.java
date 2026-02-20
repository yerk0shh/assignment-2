package com.narxoz.rpg;

import com.narxoz.rpg.builder.*;
import com.narxoz.rpg.enemy.Enemy;
import com.narxoz.rpg.factory.*;
import com.narxoz.rpg.prototype.EnemyRegistry;

public class Main {

    public static void main(String[] args) {

        EnemyDirector director = new EnemyDirector();
        EnemyRegistry registry = new EnemyRegistry();

        System.out.println("===== ABSTRACT FACTORY + BUILDER =====");

        // --- Fire Dragon ---
        Enemy fireDragon = director.createRaidBoss(
                new BossEnemyBuilder(),
                new FireComponentFactory()
        );
        fireDragon.setName("Fire Dragon");

        printEnemy(fireDragon);

        // --- Ice Dragon ---
        Enemy iceDragon = director.createRaidBoss(
                new BossEnemyBuilder(),
                new IceComponentFactory()
        );
        iceDragon.setName("Ice Dragon");

        printEnemy(iceDragon);

        // --- Shadow Dragon ---
        Enemy shadowDragon = director.createRaidBoss(
                new BossEnemyBuilder(),
                new ShadowComponentFactory()
        );
        shadowDragon.setName("Shadow Dragon");

        printEnemy(shadowDragon);

        System.out.println("\n===== PROTOTYPE REGISTRY =====");

        // Register base templates
        registry.registerTemplate("goblin",
                director.createMinion(new BasicEnemyBuilder(), new FireComponentFactory()));

        registry.registerTemplate("dragon", fireDragon);
        registry.registerTemplate("skeleton",
                director.createMinion(new BasicEnemyBuilder(), new ShadowComponentFactory()));

        System.out.println("Registered Templates: " + registry.listTemplates());

        System.out.println("\n===== VARIANTS =====");

        // Elite Goblin
        Enemy eliteGoblin = registry.createFromTemplate("goblin");
        eliteGoblin.setName("Elite Goblin");
        eliteGoblin.setHealth(eliteGoblin.getHealth() * 2);
        eliteGoblin.setDamage(eliteGoblin.getDamage() * 2);
        printEnemy(eliteGoblin);

        // Champion Goblin
        Enemy championGoblin = registry.createFromTemplate("goblin");
        championGoblin.setName("Champion Goblin");
        championGoblin.setHealth(championGoblin.getHealth() * 5);
        championGoblin.setDamage(championGoblin.getDamage() * 5);
        printEnemy(championGoblin);

        // Goblin King
        Enemy goblinKing = registry.createFromTemplate("goblin");
        goblinKing.setName("Goblin King");
        goblinKing.setHealth(goblinKing.getHealth() * 10);
        goblinKing.setDamage(goblinKing.getDamage() * 10);
        printEnemy(goblinKing);

        // Ice Dragon Variant
        Enemy iceDragonElite = registry.createFromTemplate("dragon");
        iceDragonElite.setName("Elite Fire Dragon");
        iceDragonElite.setHealth(iceDragonElite.getHealth() * 2);
        printEnemy(iceDragonElite);

        System.out.println("\n===== DEEP COPY PROOF =====");

        Enemy original = registry.createFromTemplate("goblin");
        Enemy clone = registry.createFromTemplate("goblin");

        clone.setHealth(9999);

        System.out.println("Original health: " + original.getHealth());
        System.out.println("Clone health: " + clone.getHealth());
    }

    private static void printEnemy(Enemy enemy) {
        System.out.println("---------------------------");
        System.out.println("Name: " + enemy.getName());
        System.out.println("Health: " + enemy.getHealth());
        System.out.println("Damage: " + enemy.getDamage());
        System.out.println("Defense: " + enemy.getDefense());
        System.out.println("Speed: " + enemy.getSpeed());
        System.out.println("Element: " + enemy.getElement());
        System.out.println("AI: " + enemy.getAIBehavior());
        System.out.println("Abilities count: " + enemy.getAbilities().size());
    }
}