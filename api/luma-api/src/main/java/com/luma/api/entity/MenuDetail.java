package com.luma.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "menu_details")
public class MenuDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "menu_detail_id")
    private Integer menuDetailId;

    @Column(name = "menu_id", nullable = false)
    private Integer menuId;

    @Column(name = "size", nullable = false, length = 50)
    private String size;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    // Constructor
    public MenuDetail() {
    }

    // Getter dan Setter
    public Integer getMenuDetailId() {
        return menuDetailId;
    }

    public void setMenuDetailId(Integer menuDetailId) {
        this.menuDetailId = menuDetailId;
    }

    public Integer getMenuId() {
        return menuId;
    }

    public void setMenuId(Integer menuId) {
        this.menuId = menuId;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
