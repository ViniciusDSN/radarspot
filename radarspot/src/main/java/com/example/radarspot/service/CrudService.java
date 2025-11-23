package com.example.radarspot.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CrudService<T, ID, DTO> {
    DTO create(DTO dto);

    DTO getOne(ID id);

    Page<DTO> getAll(Pageable pageable, String filter);

    DTO update(ID id, DTO dto);

    void delete(ID id);
}
