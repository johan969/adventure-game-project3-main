package se.sprinto.hakan.adventuregame.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sprinto.hakan.adventuregame.dao.FileStatisticsDao;
import se.sprinto.hakan.adventuregame.model.Statistics;

import java.util.ArrayList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class MockStatisticsServiceTest {

    @Mock
    FileStatisticsDao fileStatisticsDao;

    @InjectMocks
    StatisticsService statisticsService;

    @Test
    public void getStatistics(){

        List<Statistics> stats = new ArrayList<>();
        stats.add(new Statistics("Johan", 100));
        stats.add(new Statistics("Niklas", 200));
        stats.add(new Statistics("Ulf", 50));

        Mockito.when(fileStatisticsDao.loadAll()).thenReturn(stats);
        System.out.println(statisticsService.getSortedStatistics());

        assertEquals("Niklas", stats.get(0).getPlayerName());
        assertEquals(200, stats.get(0).getScore());

        assertEquals("Johan", stats.get(1).getPlayerName());
        assertEquals(100, stats.get(1).getScore());

        assertEquals("Ulf", stats.get(2).getPlayerName());
        assertEquals(50, stats.get(2).getScore());

    }


}
