package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.UfoSightingDao;
import com.xworkz.cothas.dao.impl.UfoSightingDaoImpl;
import com.xworkz.cothas.dto.UfoSightingDto;
import com.xworkz.cothas.service.UfoSightingService;

public class UfoSightingServiceImpl implements UfoSightingService {

    UfoSightingDao ufoSightingDao = new UfoSightingDaoImpl();

    @Override
    public boolean saveUfoSighting(UfoSightingDto ufoSightingDto) {

        return ufoSightingDao.saveUfoSighting(ufoSightingDto);
    }
}