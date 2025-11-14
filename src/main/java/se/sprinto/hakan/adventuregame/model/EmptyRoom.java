package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class EmptyRoom implements Room {


    @Override
    public void enterRoom(Player player, UI ui) {

        ui.showMessage("Du kliver in i ett tomt rum");

        if (player.hasWand()) {
            ui.showMessage("Du viftar med din trollstav, och en dörr uppenbara sig ");
            String input = ui.getInput("Vill du undersöka dörren? (Ja/nej)");

            if (input.equalsIgnoreCase("Ja") && player.hasCellarKey() && player.hasFoundKey()) {
                ui.showMessage("Du testar nyckeln du hittde i förrådet och den passar");
                ui.showMessage("Du öppnar dörren och hittar en kista");
                ui.showMessage("Du öppnar kistan med nyckel från skattkammaren och hittar ett svärd");
                player.setSword(true);
                player.addScore(100);

            } else if (input.equalsIgnoreCase("Ja")&& player.hasCellarKey()) {
                ui.showMessage("Du testar nyckeln du hittde i förrådet och den passar");
                ui.showMessage("Du öppnar dörren och hittar en kista");
                ui.showMessage("Du testar öppna kistan men den är låst");
                ui.showMessage("Du lämnar rummet");

            }else if (input.equalsIgnoreCase("Ja")){
                ui.showMessage("Du undersöker dören men den är låst");

            }else {
                ui.showMessage("Du lämnar rummet");
            }

        } else {
            ui.showMessage("Du tittar dig omkring men hittar inget så du lämnar rummet");
        }
    }
}
