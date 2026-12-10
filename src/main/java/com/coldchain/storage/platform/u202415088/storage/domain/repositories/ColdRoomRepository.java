package com.coldchain.storage.platform.u202415088.storage.domain.repositories;

import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

public interface ColdRoomRepository {
    List<ColdRoom> findAll();

    ColdRoom save(ColdRoom maintenanceTask);
}
