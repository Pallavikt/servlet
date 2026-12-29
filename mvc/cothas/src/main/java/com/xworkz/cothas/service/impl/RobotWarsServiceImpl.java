package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.RobotWarsDao;
import com.xworkz.cothas.dao.impl.RobotWarsDaoImpl;
import com.xworkz.cothas.dto.RobotWarsDto;
import com.xworkz.cothas.service.RobotWarsService;

public class RobotWarsServiceImpl implements RobotWarsService {

    private RobotWarsDao robotWarsDao = new RobotWarsDaoImpl();

    @Override
    public boolean saveRobot(RobotWarsDto robotWarsDto) {

        return robotWarsDao.saveRobot(robotWarsDto);
    }
}