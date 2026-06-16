package com.uglyphotos.application.view.repository;

import java.util.UUID;

public interface ViewCountRepository {

    long increment(UUID exposureId);

    long countByExposureId(UUID exposureId);
}
