
package com.luma.api.controller;

import com.luma.api.entity.Menu;
import com.luma.api.service.MenuService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/menus")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    // READ: Mengambil semua menu
    @GetMapping
    public ResponseEntity<List<Menu>> getAllMenus() {
        return ResponseEntity.ok(menuService.getAllMenus());
    }

    // READ: Mengambil menu berdasarkan ID
    @GetMapping("/{id}")
    public ResponseEntity<Menu> getMenuById(@PathVariable Integer id) {
        return menuService.getMenuById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE: Menambahkan menu baru
    @PostMapping
    public ResponseEntity<Menu> createMenu(@RequestBody Menu menu) {
        Menu newMenu = menuService.createMenu(menu);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newMenu);
    }

    // UPDATE: Mengubah data menu
    @PutMapping("/{id}")
    public ResponseEntity<Menu> updateMenu(
            @PathVariable Integer id,
            @RequestBody Menu menu) {

        try {
            return ResponseEntity.ok(menuService.updateMenu(id, menu));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE: Menghapus menu
   @DeleteMapping("/{id}")
public ResponseEntity<?> deleteMenu(@PathVariable Integer id) {

    try {
        menuService.deleteMenu(id);
        return ResponseEntity.noContent().build();

    } catch (Exception e) {
        e.printStackTrace();

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(e.getClass().getSimpleName() + ": " + e.getMessage());
    }
    }
}
