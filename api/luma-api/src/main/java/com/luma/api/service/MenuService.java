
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
        Menu existingMenu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu tidak ditemukan"));

        existingMenu.setCategoryId(menuDetails.getCategoryId());
        existingMenu.setMenuName(menuDetails.getMenuName());
        existingMenu.setPrice(menuDetails.getPrice());
        existingMenu.setImage(menuDetails.getImage());
        existingMenu.setStatus(menuDetails.getStatus());

        return menuRepository.save(existingMenu);
    }

    // DELETE: Menghapus menu
    public void deleteMenu(Integer id) {
        Menu existingMenu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu tidak ditemukan"));

        menuRepository.delete(existingMenu);
    }
}
