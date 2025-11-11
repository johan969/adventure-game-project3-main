package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

import static org.junit.jupiter.api.Assertions.*;

class EmptyRoomTest {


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
    void emptyRoomHasEverything() {

        player.setWand(true);
        player.setCellarKey(true);
        player.setFoundKey(true);

        fakeUI.setInput("ja");

        new EmptyRoom().enterRoom(player,fakeUI);

        assertTrue(player.hasSword());
        assertEquals(100,player.getScore());

    }

    @Test
    void emptyRoomHasNothing (){

        fakeUI.setInput("ja");
        new EmptyRoom().enterRoom(player,fakeUI);
        assertFalse(player.hasSword());
    }
}