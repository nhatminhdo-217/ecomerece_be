package nhatm.project.ecommerce_be.model;

import jakarta.persistence.Column;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.LocalDateTime;

public class BaseEntity {
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist //This annotation is one of JPA lifecycle callbacks.
    protected void onCreate() { //Call this func before insert to database
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate //Also a JPA lifecycle callback annotation.
    protected void onUpdate() {//Call this func before update to database
        this.updatedAt = LocalDateTime.now();
    }
}
