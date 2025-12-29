package com.example.NoticeBoard;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notices")
public class NoticeBoardController {

    @Autowired
    private NoticeBoardRepository noticeBoardRepository;

    @PostMapping
    public ResponseEntity<NoticeBoard> createNotice(@RequestBody NoticeBoard notice) {
        NoticeBoard savedNotice = noticeBoardRepository.save(notice);
        return ResponseEntity.ok(savedNotice);
    }

    @GetMapping
    public ResponseEntity<List<NoticeBoard>> getAllNotices() {
        List<NoticeBoard> notices = noticeBoardRepository.findAll();
        return ResponseEntity.ok(notices);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoticeBoard> getNoticeById(@PathVariable Long id) {
        Optional<NoticeBoard> notice = noticeBoardRepository.findById(id);
        return notice.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/author/{authorName}")
    public ResponseEntity<List<NoticeBoard>> getNoticesByAuthor(@PathVariable String authorName) {
        List<NoticeBoard> notices = noticeBoardRepository.findByAuthor(authorName);
        return ResponseEntity.ok(notices);
    }

    @GetMapping("/active")
    public ResponseEntity<List<NoticeBoard>> getActiveNotices() {
        List<NoticeBoard> notices = noticeBoardRepository.findByIsActiveTrue();
        return ResponseEntity.ok(notices);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoticeBoard> updateNotice(@PathVariable Long id, @RequestBody NoticeBoard noticeDetails) {
        Optional<NoticeBoard> optionalNotice = noticeBoardRepository.findById(id);

        if (optionalNotice.isPresent()) {
            NoticeBoard notice = optionalNotice.get();
            notice.setTitle(noticeDetails.getTitle());
            notice.setContent(noticeDetails.getContent());
            notice.setAuthor(noticeDetails.getAuthor());
            notice.setIsActive(noticeDetails.getIsActive());

            NoticeBoard updatedNotice = noticeBoardRepository.save(notice);
            return ResponseEntity.ok(updatedNotice);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNotice(@PathVariable Long id) {
        if (noticeBoardRepository.existsById(id)) {
            noticeBoardRepository.deleteById(id);
            return ResponseEntity.ok("Notice deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<NoticeBoard>> searchNotices(@RequestParam String keyword) {
        List<NoticeBoard> notices = noticeBoardRepository.findByTitleContainingIgnoreCase(keyword);
        return ResponseEntity.ok(notices);
    }
}