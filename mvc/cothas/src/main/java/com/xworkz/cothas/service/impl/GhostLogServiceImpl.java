package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.GhostLogDao;
import com.xworkz.cothas.dao.impl.GhostLogDaoImpl;
import com.xworkz.cothas.dto.GhostLogDto;
import com.xworkz.cothas.service.GhostLogService;

public class GhostLogServiceImpl implements GhostLogService {

    GhostLogDao ghostLogDao = new GhostLogDaoImpl();

    @Override
    public boolean saveGhostLog(GhostLogDto ghostLogDto) {

        return ghostLogDao.saveGhostLog(ghostLogDto);
    }
}