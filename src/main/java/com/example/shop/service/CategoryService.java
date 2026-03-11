package com.example.shop.service;

import com.example.shop.dto.CategoryRequest;
import com.example.shop.entity.Category;
import com.example.shop.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("分類不存在，id=" + id));
    }

    @Transactional
    public Category create(CategoryRequest request) {
        if (categoryRepository.existsByName(request.getName())) {
            throw new IllegalArgumentException("分類名稱已存在");
        }
        return categoryRepository.save(Category.builder().name(request.getName()).build());
    }

    @Transactional
    public void delete(Long id) {
        categoryRepository.delete(findById(id));
    }
}
