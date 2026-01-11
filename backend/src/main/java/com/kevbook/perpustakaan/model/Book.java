package com.kevbook.perpustakaan.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "books")
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Judul buku tidak boleh kosong")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Penulis tidak boleh kosong")
    @Column(nullable = false)
    private String author;
    
    @NotBlank(message = "ISBN tidak boleh kosong")
    @Column(nullable = false, unique = true)
    private String isbn;
    
    @NotBlank(message = "Penerbit tidak boleh kosong")
    @Column(nullable = false)
    private String publisher;
    
    @NotNull(message = "Tahun terbit tidak boleh kosong")
    @Column(nullable = false)
    private Integer publishYear;
    
    @NotBlank(message = "Kategori tidak boleh kosong")
    @Column(nullable = false)
    private String category;
    
    @Column(length = 2000)
    private String description;
    
    @NotNull(message = "Jumlah halaman tidak boleh kosong")
    @Column(nullable = false)
    private Integer pages;
    
    @NotBlank(message = "Bahasa tidak boleh kosong")
    @Column(nullable = false)
    private String language;
    
    @Column(nullable = false)
    private Integer stock;
    
    @Column(nullable = false)
    private Integer available;
    
    @Column(name = "cover_image")
    private String coverImage;
    
    @Column(name = "created_at")
    private LocalDate createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDate.now();
        if (available == null) {
            available = stock;
        }
    }

    // Constructors
    public Book() {}

    public Book(Long id, String title, String author, String isbn, String publisher, Integer publishYear,
                String category, String description, Integer pages, String language, Integer stock,
                Integer available, String coverImage, LocalDate createdAt) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publisher = publisher;
        this.publishYear = publishYear;
        this.category = category;
        this.description = description;
        this.pages = pages;
        this.language = language;
        this.stock = stock;
        this.available = available;
        this.coverImage = coverImage;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    
    public Integer getPublishYear() { return publishYear; }
    public void setPublishYear(Integer publishYear) { this.publishYear = publishYear; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getPages() { return pages; }
    public void setPages(Integer pages) { this.pages = pages; }
    
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    
    public Integer getAvailable() { return available; }
    public void setAvailable(Integer available) { this.available = available; }
    
    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
    
    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
}
