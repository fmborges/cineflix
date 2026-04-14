package com.cineflix.mapper;

import com.cineflix.controller.request.CategoryRequest;
import com.cineflix.controller.response.CategoryResponse;
import com.cineflix.infrastructure.entity.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {

    public static Category toCategory(CategoryRequest categoryRequest) {
        return Category
                .builder()
                .name(categoryRequest.nome())
                .build();

    }
    public static CategoryResponse toCategoryResponse(Category category) {
        return CategoryResponse
                .builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
