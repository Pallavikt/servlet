package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.ArcadeScoreDao;
import com.xworkz.cothas.dao.impl.ArcadeScoreDaoImpl;
import com.xworkz.cothas.dto.ArcadeScoreDto;
import com.xworkz.cothas.service.ArcadeScoreService;

public class ArcadeScoreServiceImpl implements ArcadeScoreService {

    ArcadeScoreDao arcadeScoreDao = new ArcadeScoreDaoImpl();

    @Override
    public boolean saveArcadeScore(ArcadeScoreDto arcadeScoreDto) {

        return arcadeScoreDao.saveArcadeScore(arcadeScoreDto);
    }
}