package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;
import static org.junit.jupiter.api.Assertions.*;

class ForestRoomTest {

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
    void forestRoomInputJa() {
        fakeUI = new FakeUI();
        fakeUI.setInput("ja");

        new ForestRoom().enterRoom(player, fakeUI);

        assertTrue(player.hasFoundKey());

    }

    @Test
    void forestRoomInputNej() {
        fakeUI = new FakeUI();
        fakeUI.setInput("nej");

        new ForestRoom().enterRoom(player, fakeUI);

        assertFalse(player.hasFoundKey());

    }

}