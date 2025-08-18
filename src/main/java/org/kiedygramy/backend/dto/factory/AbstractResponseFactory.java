package org.kiedygramy.backend.dto.factory;

import org.kiedygramy.backend.dto.BaseResponse;
import org.kiedygramy.backend.model.BaseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.web.PagedModel;

import java.util.List;

public abstract class AbstractResponseFactory<T extends BaseResponse, M extends BaseEntity> {

    abstract T map(final M baseEntity);

    List<T> map(final List<M> baseEntities) {
        return baseEntities.stream()
                           .map(this::map)
                           .toList();
    }

    PagedModel<T> map(final Page<M> page) {
        return new PagedModel<>(new PageImpl<>(map(page.getContent()), page.getPageable(), page.getTotalElements()));
    }
}
