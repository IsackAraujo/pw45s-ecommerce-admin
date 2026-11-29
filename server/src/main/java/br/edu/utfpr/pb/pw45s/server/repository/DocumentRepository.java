package br.edu.utfpr.pb.pw45s.server.repository;

import br.edu.utfpr.pb.pw45s.server.model.Document;
import br.edu.utfpr.pb.pw45s.server.model.DocumentType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    Document findFirstByOrderIdAndTypeOrderByUploadDateDesc(Long orderId, DocumentType type);
}
