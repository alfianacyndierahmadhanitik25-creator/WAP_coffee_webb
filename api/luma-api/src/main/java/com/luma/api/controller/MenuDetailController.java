
package com.luma.api.controller;

import com.luma.api.entity.MenuDetail;
import com.luma.api.service.MenuDetailService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/menu-details")
public class MenuDetailController {

    private final MenuDetailService menuDetailService;

    public MenuDetailController(
            MenuDetailService menuDetailService) {

        this.menuDetailService = menuDetailService;
    }

    // READ: Mengambil semua menu details
    @GetMapping
    public ResponseEntity<List<MenuDetail>> getAllMenuDetails() {

        return ResponseEntity.ok(
                menuDetailService.getAllMenuDetails()
        );
    }

    // READ: Mengambil menu detail berdasarkan ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuDetail> getMenuDetailById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                menuDetailService.getMenuDetailById(id)
        );
    }

    // READ: Mengambil detail berdasarkan menu ID
    @GetMapping("/menu/{menuId}")
    public ResponseEntity<List<MenuDetail>> getMenuDetailsByMenuId(
            @PathVariable Integer menuId) {

        return ResponseEntity.ok(
                menuDetailService.getMenuDetailsByMenuId(menuId)
        );
    }

    // CREATE: Menambahkan menu detail
    @PostMapping
    public ResponseEntity<MenuDetail> createMenuDetail(
            @RequestBody MenuDetail menuDetail) {

        MenuDetail newDetail =
                menuDetailService.createMenuDetail(menuDetail);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newDetail);
    }

    // UPDATE: Mengubah menu detail
    @PutMapping("/{id}")
    public ResponseEntity<MenuDetail> updateMenuDetail(
            @PathVariable Integer id,
            @RequestBody MenuDetail menuDetail) {

        return ResponseEntity.ok(
                menuDetailService.updateMenuDetail(id, menuDetail)
        );
    }

    // DELETE: Menghapus menu detail
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuDetail(
            @PathVariable Integer id) {

        menuDetailService.deleteMenuDetail(id);

        return ResponseEntity.noContent().build();
    }
}
