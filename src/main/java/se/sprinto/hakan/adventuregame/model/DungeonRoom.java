package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class DungeonRoom implements Room {

    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du går ner i en kall fängelsehåla. En jätte står i vägen!");
        Enemy goblin = new Enemy("Jätte", 10000, 0, 1);

        if (player.hasSword()){
            player.setStrength(player.getStrength() + 5000);
        }

//        if (player.hasDefeatedEnemy()){
//
//            Enemy dragon = new Enemy("Smaug", 10000, 0, 1);
//            Ally wizard = new Ally("Wiz", 100);
//
//            while (player.isAlive() && dragon.isAlive()) {
//                String choice = ui.getInput("Vill du (a)ttackera eller (r)etirera?");
//                if (choice.equalsIgnoreCase("a")) {
//                    player.attack(dragon);
//                    ui.showMessage("Du attackerar Smaug! Smaugs HP: " + dragon.getHealth());
//                    if (player.hasWand())
//                        wizard.attack(dragon);
//                    ui.showMessage("Den mystiska mannen attakerar Smaug! Smaugs HP: " + dragon.getHealth());
//
//
//            }
//
//
//        }



        while (player.isAlive() && goblin.isAlive()) {
            String choice = ui.getInput("Vill du (a)ttackera eller (r)etirera?");
            if (choice.equalsIgnoreCase("a")) {
                player.attack(goblin);

                ui.showMessage("Du attackerar Jätten! Vättens HP: " + goblin.getHealth());
                if (goblin.isAlive()) {
                    goblin.attack(player);
                    ui.showMessage("Jätten attackerar dig! Ditt HP: " + player.getHealth());
                } else {
                    ui.showMessage("Du besegrade Jätten!");
                    player.setDefeatedEnemy(true);
                }
            } else if (choice.equalsIgnoreCase("r")) {
                ui.showMessage("Du springer därifrån!");
                break;
            }
        }
    }
}

