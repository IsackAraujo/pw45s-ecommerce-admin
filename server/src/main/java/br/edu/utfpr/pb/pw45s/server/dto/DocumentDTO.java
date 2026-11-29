package br.edu.utfpr.pb.pw45s.server.dto;

import br.edu.utfpr.pb.pw45s.server.model.Document;
import br.edu.utfpr.pb.pw45s.server.model.DocumentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentDTO {

    private Long id;
    private DocumentType type;
    private String originalName;
    private String contentType;
    private LocalDateTime uploadDate;
    private String userName;

    public DocumentDTO(Document document) {
        this.id = document.getId();
        this.type = document.getType();
        this.originalName = document.getOriginalName();
        this.contentType = document.getContentType();
        this.uploadDate = document.getUploadDate();
        if (document.getUser() != null) {
            this.userName = document.getUser().getDisplayName();
        }
    }
}
