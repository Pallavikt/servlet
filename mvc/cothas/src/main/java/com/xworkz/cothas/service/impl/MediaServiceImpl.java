package com.xworkz.cothas.service.impl;

import com.xworkz.cothas.dao.MediaDAO;
import com.xworkz.cothas.dao.impl.MediaDAOImpl;
import com.xworkz.cothas.dto.MediaItem;
import com.xworkz.cothas.service.MediaService;

public class MediaServiceImpl implements MediaService {

    private MediaDAO mediaDAO = new MediaDAOImpl();

    @Override
    public boolean save(MediaItem item) {

        return mediaDAO.save(item);
    }
}