package com.busanit501.real_first_project.controller;

import com.busanit501.real_first_project.dto.NoticeDTO;
import com.busanit501.real_first_project.dto.PageRequestDTO;
import com.busanit501.real_first_project.dto.PageResponseDTO;
import com.busanit501.real_first_project.service.NoticeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/notice")
@Log4j2
@RequiredArgsConstructor
public class NoticeController {

    private final NoticeService noticeService;

    // 💡 1. 컨트롤러 작동 확인용 (localhost:8080/notice/test)
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Notice Controller is Working!";
    }

    // 2. 공지사항 목록
    @GetMapping("/list")
    public String list(PageRequestDTO pageRequestDTO, Model model) {
        log.info("Notice list 진입...");
        PageResponseDTO<NoticeDTO> responseDTO = noticeService.list(pageRequestDTO);
        model.addAttribute("responseDTO", responseDTO);
        return "notice/list"; // 앞에 슬래시 없이 리턴
    }

    // 3. 공지사항 등록 화면
    @GetMapping("/register")
    public String registerGet() {
        return "notice/register";
    }

    // 4. 공지사항 등록 처리
    @PostMapping("/register")
    public String registerPost(@Valid NoticeDTO noticeDTO, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if(bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            return "redirect:/notice/register";
        }
        Long nno = noticeService.register(noticeDTO);
        redirectAttributes.addFlashAttribute("result", nno);
        return "redirect:/notice/list";
    }

    // 5. 공지사항 상세 조회/수정 화면
    // @RequestParam을 명시해 nno 값을 확실하게 매칭합니다.
    @GetMapping({"/read", "/modify"})
    public void read(@RequestParam("nno") Long nno, PageRequestDTO pageRequestDTO, Model model) {
        log.info("Notice read/modify - nno: " + nno);
        NoticeDTO noticeDTO = noticeService.readOne(nno);
        model.addAttribute("dto", noticeDTO);
    }

    // 6. 공지사항 수정 처리
    @PostMapping("/modify")
    public String modify(@Valid NoticeDTO noticeDTO, BindingResult bindingResult, PageRequestDTO pageRequestDTO, RedirectAttributes redirectAttributes) {
        if(bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            redirectAttributes.addAttribute("nno", noticeDTO.getNno());
            return "redirect:/notice/modify?" + pageRequestDTO.getLink();
        }
        noticeService.modify(noticeDTO);
        redirectAttributes.addFlashAttribute("result", "modified");
        redirectAttributes.addAttribute("nno", noticeDTO.getNno());
        return "redirect:/notice/read";
    }

    // 7. 공지사항 삭제 처리
    @PostMapping("/remove")
    public String remove(@RequestParam("nno") Long nno, RedirectAttributes redirectAttributes) {
        noticeService.remove(nno);
        redirectAttributes.addFlashAttribute("result", "removed");
        return "redirect:/notice/list";
    }
}