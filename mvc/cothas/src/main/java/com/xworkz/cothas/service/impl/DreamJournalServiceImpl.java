package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.DreamJournalDao;
import com.xworkz.cothas.dao.impl.DreamJournalDaoImpl;
import com.xworkz.cothas.dto.DreamJournalDto;
import com.xworkz.cothas.service.DreamJournalService;

public class DreamJournalServiceImpl implements DreamJournalService {

    private DreamJournalDao dreamJournalDao = new DreamJournalDaoImpl();

    @Override
    public boolean saveDream(DreamJournalDto dreamJournalDto) {

        return dreamJournalDao.saveDream(dreamJournalDto);
    }
}