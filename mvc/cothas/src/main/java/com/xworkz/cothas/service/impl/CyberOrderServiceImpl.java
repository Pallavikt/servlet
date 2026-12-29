package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.CyberOrderDao;
import com.xworkz.cothas.dao.impl.CyberOrderDaoImpl;
import com.xworkz.cothas.dto.CyberOrderDto;
import com.xworkz.cothas.service.CyberOrderService;

public class CyberOrderServiceImpl implements CyberOrderService {

    CyberOrderDao cyberOrderDao = new CyberOrderDaoImpl();

    @Override
    public int saveCyberOrder(CyberOrderDto cyberOrderDto) {

        return cyberOrderDao.saveCyberOrder(cyberOrderDto);
    }
}