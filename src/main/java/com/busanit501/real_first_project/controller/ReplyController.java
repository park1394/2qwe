package com.busanit501.real_first_project.controller;

import com.busanit501.real_first_project.dto.*;
import com.busanit501.real_first_project.service.ReplyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/replies")
@RequiredArgsConstructor
public class ReplyController {

    private final ReplyService replyService;

    @PostMapping("/")
    public ResponseEntity<Map<String, Long>> register(@Valid @RequestBody ReplyDTO replyDTO) {
        Long rno = replyService.register(replyDTO);
        return ResponseEntity.ok(Map.of("rno", rno));
    }

    @GetMapping("/list/{ino}")
    public PageResponseDTO<ReplyDTO> getList(@PathVariable("ino") Long ino, PageRequestDTO pageRequestDTO) {
        return replyService.getListOfInquiry(ino, pageRequestDTO);
    }

    @DeleteMapping("/{rno}")
    public Map<String, Long> remove(@PathVariable("rno") Long rno) {
        replyService.remove(rno);
        return Map.of("rno", rno);
    }
}