package se.sprinto.hakan.adventuregame.model;
import se.sprinto.hakan.adventuregame.dao.StatisticsDao;

import java.util.ArrayList;
import java.util.List;

public class FakeFileStatisticsDao implements StatisticsDao {



    @Override
    public void save(Statistics stat) {

    }

    @Override
    public List<Statistics> loadAll() {

        List<Statistics> stats = new ArrayList<>();

                stats.add(new Statistics("Johan", 100));
                stats.add(new Statistics("Niklas", 200));
                stats.add(new Statistics("Ulf", 50));
                return stats;
    }

}
