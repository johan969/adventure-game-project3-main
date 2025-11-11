package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CellarRoomTest {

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
    void CellarRoomPlayerInputJa() {

        fakeUI.setInput("ja");
        new CellarRoom().enterRoom(player, fakeUI);
        assertTrue(player.hasCellarKay());

    }
    @Test
    void CellarRoomPlayerHasWand() {
        player.setWand(true);

        fakeUI.setInputs(List.of("nej", "ja", "ja"));


        new CellarRoom().enterRoom(player, fakeUI);

        assertTrue(player.hasCellarKay());
    }

}