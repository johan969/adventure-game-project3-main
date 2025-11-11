package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

import static org.junit.jupiter.api.Assertions.*;

class DungeonRoomTest {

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
    void dungeonRoomSlow() {

        fakeUI = new FakeUI();
        fakeUI.setInput("a");

        new DungeonRoom().enterRoom(player, fakeUI);


        assertTrue(player.hasDefeatedEnemy());
        assertEquals(1,player.getHealth());
    }

    @Test
    void dungeonRoomFast() {

        player.setSword(true);

        fakeUI = new FakeUI();
        fakeUI.setInput("a");

        new DungeonRoom().enterRoom(player, fakeUI);


        assertTrue(player.hasDefeatedEnemy());
        assertEquals(99,player.getHealth());
    }
}