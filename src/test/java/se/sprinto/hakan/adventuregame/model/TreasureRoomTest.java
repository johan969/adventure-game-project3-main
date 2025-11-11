package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

import static org.junit.jupiter.api.Assertions.*;

class TreasureRoomTest {

    private Player player;
    private FakeUI fakeUI;

    @BeforeEach
    void setUp() {

        player = new Player.Builder()
                .name("johan")
                .health(100)
                .score(0)
                .strength(100)
                .build();

    }


    @Test
    void EnterRoomHasFoundKey() {

        fakeUI = new FakeUI();
        fakeUI.setInput("ja");
        player.setFoundKey(true);

        new TreasureRoom().enterRoom(player, fakeUI);

        assertTrue(player.hasOpenedChest());
        assertEquals(100, player.getScore());

    }

    @Test
    void EnterRoomNotFoundKey() {

        FakeUI fakeUI = new FakeUI();
        fakeUI.setInput("ja");
        player.setFoundKey(false);

        new TreasureRoom().enterRoom(player, fakeUI);

        assertFalse(player.hasOpenedChest());
        assertEquals(0, player.getScore());


    }
}