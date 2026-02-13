package com.narxoz.rpg;

import com.narxoz.rpg.characterfactory.*;
import com.narxoz.rpg.characters.GameCharacter;
import com.narxoz.rpg.equipment.EquipmentFactory;
import com.narxoz.rpg.equipment.magic.MagicFactory;
import com.narxoz.rpg.equipment.medieval.MedievalFactory;
import com.narxoz.rpg.equipment.ranger.RangerFactory;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== RPG Character Creation System ===");


        CharacterCreator warriorCreator = new WarriorCreator();
        GameCharacter warrior = warriorCreator.createCharacter();

        EquipmentFactory medieval = new MedievalFactory();
        warrior.equip(medieval);

        warrior.getStats();
        warrior.useSpecialAbility();

        System.out.println("\n------------------------\n");


        CharacterCreator mageCreator = new MageCreator();
        GameCharacter mage = mageCreator.createCharacter();

        EquipmentFactory magic = new MagicFactory();
        mage.equip(magic);

        mage.getStats();
        mage.useSpecialAbility();

        System.out.println("\n------------------------\n");

        // 🏹 Archer + Ranger
        CharacterCreator archerCreator = new ArcherCreator();
        GameCharacter archer = archerCreator.createCharacter();

        EquipmentFactory ranger = new RangerFactory();
        archer.equip(ranger);

        archer.getStats();
        archer.useSpecialAbility();
    }
}
