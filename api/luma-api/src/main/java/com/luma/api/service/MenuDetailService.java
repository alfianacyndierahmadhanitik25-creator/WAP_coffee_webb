
package com.luma.api.service;

import com.luma.api.entity.MenuDetail;
import com.luma.api.repository.MenuDetailRepository;
import com.luma.api.repository.MenuRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MenuDetailService {

    private final MenuDetailRepository menuDetailRepository;
    private final MenuRepository menuRepository;

    public MenuDetailService(
            MenuDetailRepository menuDetailRepository,
            MenuRepository menuRepository) {

        this.menuDetailRepository = menuDetailRepository;
        this.menuRepository = menuRepository;
    }

    // READ: Mengambil semua menu details
    public List<MenuDetail> getAllMenuDetails() {
        return menuDetailRepository.findAll();
    }

    // READ: Mengambil menu detail berdasarkan ID
    public MenuDetail getMenuDetailById(Integer id) {
        return menuDetailRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Menu detail tidak ditemukan"
                        ));
    }

    // READ: Mengambil detail berdasarkan menu ID
    public List<MenuDetail> getMenuDetailsByMenuId(Integer menuId) {

        if (!menuRepository.existsById(menuId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Menu tidak ditemukan"
            );
        }

        return menuDetailRepository.findByMenuId(menuId);
    }

    // CREATE: Menambahkan menu detail
    public MenuDetail createMenuDetail(MenuDetail menuDetail) {

        if (!menuRepository.existsById(menuDetail.getMenuId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Menu tidak ditemukan"
            );
        }

        return menuDetailRepository.save(menuDetail);
    }

    // UPDATE: Mengubah menu detail
    public MenuDetail updateMenuDetail(
            Integer id,
            MenuDetail menuDetail) {

        MenuDetail existingDetail = getMenuDetailById(id);

        if (!menuRepository.existsById(menuDetail.getMenuId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Menu tidak ditemukan"
            );
        }

        existingDetail.setMenuId(menuDetail.getMenuId());
        existingDetail.setSize(menuDetail.getSize());
        existingDetail.setPrice(menuDetail.getPrice());

        return menuDetailRepository.save(existingDetail);
    }

    // DELETE: Menghapus menu detail
    public void deleteMenuDetail(Integer id) {

        MenuDetail existingDetail = getMenuDetailById(id);

        menuDetailRepository.delete(existingDetail);
    }
}
