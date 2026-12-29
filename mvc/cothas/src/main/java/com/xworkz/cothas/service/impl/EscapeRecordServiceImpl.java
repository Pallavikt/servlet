package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.EscapeRecordDao;
import com.xworkz.cothas.dao.impl.EscapeRecordDaoImpl;
import com.xworkz.cothas.dto.EscapeRecordDto;
import com.xworkz.cothas.service.EscapeRecordService;

public class EscapeRecordServiceImpl implements EscapeRecordService {

    private EscapeRecordDao escapeRecordDao = new EscapeRecordDaoImpl();

    @Override
    public boolean saveRecord(EscapeRecordDto escapeRecordDto) {

        return escapeRecordDao.saveRecord(escapeRecordDto);
    }
}