package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.TimeCapsuleDao;
import com.xworkz.cothas.dao.impl.TimeCapsuleDaoImpl;
import com.xworkz.cothas.dto.TimeCapsuleDto;
import com.xworkz.cothas.service.TimeCapsuleService;

public class TimeCapsuleServiceImpl implements TimeCapsuleService {
    TimeCapsuleDao timeCapsuleDao = new TimeCapsuleDaoImpl();

    @Override
    public boolean saveTimeCapsule(TimeCapsuleDto timeCapsuleDto) {

        return timeCapsuleDao.saveTimeCapsule(timeCapsuleDto);
    }
}
