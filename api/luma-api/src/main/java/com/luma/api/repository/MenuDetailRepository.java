
package com.luma.api.repository;

import com.luma.api.entity.MenuDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuDetailRepository
        extends JpaRepository<MenuDetail, Integer> {

    List<MenuDetail> findByMenuId(Integer menuId);
}
