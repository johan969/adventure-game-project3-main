package se.sprinto.hakan.adventuregame.service;

import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.dao.StatisticsDao;
import se.sprinto.hakan.adventuregame.model.FakeFileStatisticsDao;
import se.sprinto.hakan.adventuregame.model.Statistics;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StatisticsServiceTest {

    @Test
    void getSortedStatistics() {

        StatisticsDao fakeStatisticsDao = new FakeFileStatisticsDao();
        StatisticsService fakeStatisticsService = new StatisticsService(fakeStatisticsDao);

        List<Statistics> stats = fakeStatisticsService.getSortedStatistics();





     assertEquals("Niklas", stats.get(0).getPlayerName());
     assertEquals(200, stats.get(0).getScore());

     assertEquals("Johan", stats.get(1).getPlayerName());
     assertEquals(100, stats.get(1).getScore());

     assertEquals("Ulf", stats.get(2).getPlayerName());
     assertEquals(50, stats.get(2).getScore());

    }
}