package com.example.NoticeBoard;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoticeBoardRepository extends JpaRepository<NoticeBoard, Long> {

    // Custom query methods
    List<NoticeBoard> findByAuthor(String author);

    List<NoticeBoard> findByIsActiveTrue();

    List<NoticeBoard> findByTitleContainingIgnoreCase(String keyword);
}