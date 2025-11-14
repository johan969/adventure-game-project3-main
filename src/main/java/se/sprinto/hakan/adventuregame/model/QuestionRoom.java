package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class QuestionRoom implements Room{

    public void enterRoom(Player player, UI ui){

        ui.showMessage("Du kliver in i ett mystiskt rum, och ser en mystisk man");
        ui.showMessage("Manen erbjuder en belöning till den som kan svara rätt på hans gåta");






        while (!player.hasWand()) {
            String input = ui.getInput("Vad blir större ju mer man tar bort?");
            if (input.contains("hål")){
                ui.showMessage("Du har svarat rätt, den mystiska mannen ger dig en trollstav");
                ui.showMessage("Han säger att om någonsin behöver hjälp så är det bara att vifta med trollstaven ");
                player.setWand(true);
            }else {
                String choice = ui.getInput("Du svarade fel vill du försöka igen? (ja/nej)");
                if (!choice.equalsIgnoreCase("ja")){
                    break;
                }

            }

        }


    }

}
