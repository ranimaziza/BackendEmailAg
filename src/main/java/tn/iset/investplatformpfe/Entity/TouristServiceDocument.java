package tn.iset.investplatformpfe.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;  // ← Changement ici
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tourist_service_documents")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"touristService"})  // ← IGNORE LA RELATION AU NIVEAU CLASSE
public class TouristServiceDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String fileName;
    private String fileType;
    private Long fileSize;
    @Column(nullable = false, unique = true)
    private String filePath;
    private String downloadUrl;
    @Column(name = "is_primary")
    private Boolean isPrimary = false;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tourist_service_id")
    private TouristService touristService;  // ← Plus d'annotation ici
    @Column(updatable = false)
    private LocalDateTime uploadedAt;
    @PrePersist
    protected void onCreate() {
        uploadedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public Boolean getPrimary() {
        return isPrimary;
    }

    public void setPrimary(Boolean primary) {
        isPrimary = primary;
    }

    public TouristService getTouristService() {
        return touristService;
    }

    public void setTouristService(TouristService touristService) {
        this.touristService = touristService;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}