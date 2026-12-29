package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.BountyBoardDao;
import com.xworkz.cothas.dao.impl.BountyBoardDaoImpl;
import com.xworkz.cothas.dto.BountyBoardDto;
import com.xworkz.cothas.service.BountyBoardService;

public class BountyBoardServiceImpl implements BountyBoardService {

    private BountyBoardDao bountyBoardDao = new BountyBoardDaoImpl();

    @Override
    public boolean saveBounty(BountyBoardDto bountyBoardDto) {

        return bountyBoardDao.saveBounty(bountyBoardDto);
    }
}