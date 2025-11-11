package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppInfoTest {

    AppInfo appInfo = AppInfo.getInstance();

    @Test
    void getVersion() {

      assertEquals("1.1", appInfo.getVersion());

    }

    @Test
    void getAuthor() {

        assertEquals("Johan Persson", appInfo.getAuthor());


    }
}