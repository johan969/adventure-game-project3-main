package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;
import se.sprinto.hakan.adventuregame.view.ScannerUI;
import se.sprinto.hakan.adventuregame.view.UI;

import static org.junit.jupiter.api.Assertions.*;

class QuestionRoomTest {

    private Player player;
    private FakeUI fakeUI;

    @BeforeEach
    void setUp() {

        fakeUI = new FakeUI();
        player = new Player.Builder()
                .name("johan")
                .health(100)
                .score(0)
                .strength(100)
                .build();
    }

    @Test
    void QuestionRoomCorrectAnswer() {

        fakeUI.setInput("ett hål");
        new QuestionRoom().enterRoom(player, fakeUI);
        assertTrue(player.hasWand());

    }

    @Test
    void QuestionRoomWrongAnswer() {

        fakeUI.setInput("vet inte");
        assertFalse(player.hasWand());
    }
}