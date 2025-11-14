package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class CellarRoom implements Room{


    @Override
    public void enterRoom(Player player, UI ui) {



        ui.showMessage("Du kliver in i källaren och hör hur dörren bakom dig stängs och går i baklås");

        while  (true) {

            String choice = ui.getInput("Vill du undersöka dörren? (ja/nej)");
            if(choice.equalsIgnoreCase("ja")){
                if (player.hasCellarKey()) {
                    ui.showMessage("Du öppnar dörren med nyckeln!");
                    break;
                } if (player.hasWand()) {
                    ui.showMessage("Du viftar med din trollstav och dörren öppnar sig");
                    break;
                }else {
                    ui.showMessage("Dörren är låst");
                }
            }else {
                ui.showMessage("Du ignorerar dörren");
            }

            String choice2 = ui.getInput("Vill du undersöka rummet? (ja/nej) ");

            if(choice2.equalsIgnoreCase("ja")){
                if (!player.hasCellarKey()){
                    ui.showMessage("Du undersöker rummet och hittar en nyckel under en vas");
                    player.setCellarKey(true);
                }else {
                    ui.showMessage("Du undersöker rummet men hittar inget mer");
                }

            }

        }

    }
}
