package com.luma.api.service;

import com.luma.api.entity.Menu;
import com.luma.api.repository.MenuRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuService {

    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    // READ: Mengambil semua menu
    public List<Menu> getAllMenus() {
        return menuRepository.findAll();
    }

    // READ: Mengambil menu berdasarkan ID
    public Optional<Menu> getMenuById(Integer id) {
        return menuRepository.findById(id);
    }

    // CREATE: Menambahkan menu baru
    public Menu createMenu(Menu menu) {
        return menuRepository.save(menu);
    }

    // UPDATE: Mengubah data menu
    public Menu updateMenu(Integer id, Menu menuDetails) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu tidak ditemukan"));

        menu.setCategoryId(menuDetails.getCategoryId());
        menu.setMenuName(menuDetails.getMenuName());
        menu.setPrice(menuDetails.getPrice());
        menu.setImage(menuDetails.getImage());
        menu.setStatus(menuDetails.getStatus());

        return menuRepository.save(menu);
    }

    // DELETE: Menghapus menu
    public void deleteMenu(Integer id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu tidak ditemukan"));

        menuRepository.delete(menu);
    }
}
